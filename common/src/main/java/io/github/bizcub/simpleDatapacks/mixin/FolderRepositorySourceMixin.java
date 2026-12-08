package io.github.bizcub.simpleDatapacks.mixin;

import io.github.bizcub.simpleDatapacks.PackMenuVisibility;
import io.github.bizcub.simpleDatapacks.config.Config;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.nio.file.Path;
import java.util.function.Consumer;

@Mixin(FolderRepositorySource.class)
public class FolderRepositorySourceMixin {

    @Shadow @Final private PackType packType;

    @ModifyVariable(method = "lambda$loadPacks$0", at = @At("STORE"))
    private Pack sd$classifyPack(Pack pack, Consumer<Pack> consumer, Path path) {
        if (pack != null && Config.get().filterPacksByType()) {
            ((PackMenuVisibility) pack).simpleDatapacks$hideFromMenu(PackMenuVisibility.isOppositeType(path, packType));
        }
        return pack;
    }

    @ModifyArg(method = "discoverPacks", at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;)V"))
    private static String sd$suppressEntryLog(String message) {
        return Config.get().hideNonPackPathsInLog() ? message.replace(" '{}'", "") : message;
    }
}
