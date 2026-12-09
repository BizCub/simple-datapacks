package io.github.bizcub.simpleDatapacks;

import com.google.common.collect.MapMaker;
import net.minecraft.server.packs.PackType;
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

    public static void classify(Pack pack, Path path, PackType type) {
        if (isOppositeType(path, type)) {
            HIDDEN_PACKS.add(pack);
        }
    }

    public static boolean isHidden(Pack pack) {
        return pack != null && HIDDEN_PACKS.contains(pack);
    }

    private static boolean isOppositeType(Path path, PackType type) {
        String expected = type == PackType.CLIENT_RESOURCES ? "assets" : "data";
        String opposite = type == PackType.CLIENT_RESOURCES ? "data" : "assets";
        if (Files.isDirectory(path)) {
            return !Files.isDirectory(path.resolve(expected)) && Files.isDirectory(path.resolve(opposite));
        }
        try (ZipFile zip = new ZipFile(path.toFile())) {
            boolean hasOpposite = false;
            var entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.startsWith(expected + "/")) return false;
                hasOpposite |= name.startsWith(opposite + "/");
            }
            return hasOpposite;
        } catch (IOException e) {
            return false;
        }
    }
}
