package io.github.bizcub.simpleDatapacks;

import com.google.common.collect.MapMaker;
import net.minecraft.server.packs.repository.Pack;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Set;
import java.util.zip.ZipFile;

public final class PackMenuVisibility {
    private static final Set<Pack> HIDDEN_PACKS = Collections.newSetFromMap(new MapMaker().weakKeys().makeMap());

    private PackMenuVisibility() {}

    public static void classify(Pack pack, Path path) {
        if (isDataOnly(path)) {
            HIDDEN_PACKS.add(pack);
        }
    }

    public static boolean isHidden(Pack pack) {
        return pack != null && HIDDEN_PACKS.contains(pack);
    }

    private static boolean isDataOnly(Path path) {
        if (Files.isDirectory(path)) {
            return !Files.isDirectory(path.resolve("assets")) && Files.isDirectory(path.resolve("data"));
        }
        try (ZipFile zip = new ZipFile(path.toFile())) {
            boolean hasData = false;
            var entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.startsWith("assets/")) return false;
                hasData |= name.startsWith("data/");
            }
            return hasData;
        } catch (IOException e) {
            return false;
        }
    }
}
