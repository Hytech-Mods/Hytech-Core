package com.hytech.core;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

/**
 * Core library plugin for Hytech modding projects.
 * Provides shared utilities and services for other Hytech mods.
 */
public class HytechCore extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public HytechCore(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo()
                .log("Initializing " + this.getName() + " version " + this.getManifest().getVersion().toString());
    }

    @Override
    protected void setup() {
        LOGGER.atInfo().log("Setting up " + this.getName());
    }
}
