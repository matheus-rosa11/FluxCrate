package com.matheus.fluxcrate;

import com.matheus.fluxcrate.registry.BlockEntityRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.matheus.fluxcrate.registry.BlockRegistry;
import com.matheus.fluxcrate.registry.ItemRegistry;

public class FluxCrate implements ModInitializer {
	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
    public static final String MOD_ID = "fluxcrate";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

        LOGGER.info("[FluxCrate] Inicializando registros...");

        try {
            BlockRegistry.registerAll();
            ItemRegistry.registerAll();
            BlockEntityRegistry.registerAll();
            LOGGER.info("[FluxCrate] Pronto.");
        } catch (Exception e) {
            LOGGER.error("[FluxCrate] Falha ao registrar componentes do mod", e);
        }

		LOGGER.info("Hello Fabric world!");
	}
}