package io.github.bizcub.simpleDatapacks.mixin;

import io.github.bizcub.simpleDatapacks.PackMenuVisibility;
import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Pack.class)
public class PackMixin implements PackMenuVisibility {
    @Unique private boolean sd$hiddenFromMenu;

    @Override
    public boolean simpleDatapacks$isHiddenFromMenu() {
        return sd$hiddenFromMenu;
    }

    @Override
    public void simpleDatapacks$hideFromMenu(boolean hidden) {
        sd$hiddenFromMenu = hidden;
    }
}
