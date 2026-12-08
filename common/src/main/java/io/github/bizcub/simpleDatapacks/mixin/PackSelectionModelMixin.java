package io.github.bizcub.simpleDatapacks.mixin;

import io.github.bizcub.simpleDatapacks.PackMenuVisibility;
import io.github.bizcub.simpleDatapacks.config.Config;
import net.minecraft.client.gui.screens.packs.PackSelectionModel;
import net.minecraft.server.packs.repository.PackRepository;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.stream.Stream;

@Mixin(PackSelectionModel.class)
public class PackSelectionModelMixin {
    @Shadow @Final private PackRepository repository;

    @Inject(method = {"getSelected", "getUnselected"}, at = @At("RETURN"), cancellable = true)
    private void sd$filterPacks(CallbackInfoReturnable<Stream<PackSelectionModel.Entry>> cir) {
        if (Config.get().filterPacksByType()) {
            cir.setReturnValue(cir.getReturnValue().filter(entry ->
                    !(repository.getPack(entry.getId()) instanceof PackMenuVisibility visibility)
                            || !visibility.simpleDatapacks$isHiddenFromMenu()));
        }
    }
}
