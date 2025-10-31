package com.matheus.fluxcrate.registry;

import com.matheus.fluxcrate.FluxCrate;
import com.matheus.fluxcrate.blockentity.FluxCrateBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockEntityRegistry {
    private BlockEntityRegistry() {}

    public static BlockEntityType<FluxCrateBlockEntity> FLUX_CRATE_BE;

    public static void registerAll() {
        try {
            FLUX_CRATE_BE = Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    new Identifier(FluxCrate.MOD_ID, "flux_crate"),
                    BlockEntityType.Builder.create(FluxCrateBlockEntity::new, BlockRegistry.FLUX_CRATE).build(null)
            );

            FluxCrate.LOGGER.info("[FluxCrate] BlockEntityType registrado: flux_crate");
        } catch (Exception e) {
            FluxCrate.LOGGER.error("[FluxCrate] Erro ao registrar BlockEntityType: flux_crate", e);
        }
    }
}
