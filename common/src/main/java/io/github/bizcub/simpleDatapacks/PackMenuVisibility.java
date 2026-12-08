package io.github.bizcub.simpleDatapacks;

import net.minecraft.server.packs.PackType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipFile;

public interface PackMenuVisibility {
    boolean simpleDatapacks$isHiddenFromMenu();

    void simpleDatapacks$hideFromMenu(boolean hidden);

    static boolean isOppositeType(Path path, PackType type) {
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
