package com.matheus.fluxcrate.block;

import com.matheus.fluxcrate.blockentity.FluxCrateBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class FluxCrateBlock extends BlockWithEntity {
    public FluxCrateBlock(Settings settings) {
        super(settings);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new FluxCrateBlockEntity(pos, state);
    }

    /** Quando o bloco é substituído (quebrado), derruba o conteúdo. */
    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (state.getBlock() != newState.getBlock()) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof FluxCrateBlockEntity crate) {
                if (!world.isClient) {
                    crate.getItems().forEach(stack -> {
                        if (!stack.isEmpty()) {
                            ItemEntity item = new ItemEntity(world,
                                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                                    stack.copy());
                            world.spawnEntity(item);
                        }
                    });
                }
                world.removeBlockEntity(pos);
            }
            super.onStateReplaced(state, world, pos, newState, moved);
        }
    }

    /** (Opcional) Evitar abrir GUI por enquanto — virá no próximo passo */
    @Override
    public ActionResult onUse(
            BlockState state,
            World world,
            BlockPos pos,
            PlayerEntity player,
            Hand hand,
            BlockHitResult hit
    ) {
        if (world.isClient) {
            return net.minecraft.util.ActionResult.SUCCESS; // lado do cliente "ok, clique reconhecido"
        }
        return net.minecraft.util.ActionResult.CONSUME_PARTIAL; // no servidor, consumimos parcialmente (sem efeito)
    }
}
