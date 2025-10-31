package com.matheus.fluxcrate.registry;

import com.matheus.fluxcrate.FluxCrate;
import com.matheus.fluxcrate.block.FluxCrateBlock;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class BlockRegistry {
    private BlockRegistry() {}

    public static final String FLUX_CRATE_ID = "flux_crate";

    public static final Block FLUX_CRATE = new FluxCrateBlock(
            FabricBlockSettings
                    .create()
                    .mapColor(MapColor.IRON_GRAY)
                    .strength(2.5f, 6.0f)
                    .sounds(BlockSoundGroup.METAL)
                    .requiresTool()
    );

    public static void registerAll() {
        try {
            Identifier id = new Identifier(FluxCrate.MOD_ID, FLUX_CRATE_ID);
            Registry.register(Registries.BLOCK, id, FLUX_CRATE);
            FluxCrate.LOGGER.info("[FluxCrate] Erro ao registrar blocos");
        } catch (Exception e) {
            FluxCrate.LOGGER.error("[FluxCrate] Erro ao registrar blocos", e);
        }
    }
}
