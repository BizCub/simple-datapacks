package io.github.bizcub.simpleDatapacks.config;

import io.github.bizcub.simpleConfigLib.autoconfig.ConfigHolder;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.*;
import io.github.bizcub.simpleDatapacks.Main;

import java.util.List;

@AutoConfig(name = Main.MOD_ID, fileName = Main.MOD_ID, translate = true)
public class SimpleConfig implements Config {

    public static ConfigHolder<SimpleConfig> getInstance() {
        return ConfigHolder.register(SimpleConfig.class);
    }
    
    public List<String> requiredDatapacksPaths = Config.super.requiredDatapacksPaths();

    public List<String> optionalDatapacksPaths = Config.super.optionalDatapacksPaths();

    @Tooltip
    public boolean copyDatapacks = Config.super.copyDatapacks();

    @Tooltip
    public boolean validatePackTypes = Config.super.validatePackTypes();

    @Tooltip
    public boolean enableFeatures = Config.super.enableFeatures();

    @Tooltip
    @DependsOn(field = "enableFeatures")
    public boolean globalFeatures = Config.super.globalFeatures();

    @Tooltip
    public boolean sendRestartWarning = Config.super.sendRestartWarning();

    @Tooltip
    public boolean shouldApplyRequiredPacksToExistingWorld = Config.super.shouldApplyRequiredPacksToExistingWorld();

    @Tooltip
    public boolean hideNonPackPathsInLog = Config.super.hideNonPackPathsInLog();

    @Override
    public boolean copyDatapacks() {
        return this.copyDatapacks;
    }

    @Override
    public boolean shouldApplyRequiredPacksToExistingWorld() {
        return this.shouldApplyRequiredPacksToExistingWorld;
    }

    @Override
    public boolean enableFeatures() {
        return this.enableFeatures;
    }

    @Override
    public boolean globalFeatures() {
        return this.globalFeatures;
    }

    @Override
    public boolean sendRestartWarning() {
        return this.sendRestartWarning;
    }

    @Override
    public boolean hideNonPackPathsInLog() {
        return this.hideNonPackPathsInLog;
    }

    @Override
    public boolean validatePackTypes() {
        return this.validatePackTypes;
    }

    @Override
    public List<String> requiredDatapacksPaths() {
        return this.requiredDatapacksPaths;
    }

    @Override
    public List<String> optionalDatapacksPaths() {
        return this.optionalDatapacksPaths;
    }
}
