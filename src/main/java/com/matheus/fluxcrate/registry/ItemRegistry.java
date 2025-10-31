package com.matheus.fluxcrate.registry;

import com.matheus.fluxcrate.FluxCrate;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ItemRegistry {
    private ItemRegistry() {}

    public static void registerAll() {
        try {
            Identifier id = new Identifier(FluxCrate.MOD_ID, BlockRegistry.FLUX_CRATE_ID);
            BlockItem blockItem = new BlockItem(BlockRegistry.FLUX_CRATE, new Item.Settings());
            Registry.register(Registries.ITEM, id, blockItem);
            FluxCrate.LOGGER.info("[FluxCrate] Erro ao registrar itens");
        } catch (Exception e) {
            FluxCrate.LOGGER.error("[FluxCrate] Erro ao registrar itens", e);
        }
    }
}
