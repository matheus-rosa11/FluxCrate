package com.matheus.fluxcrate.blockentity;

import com.matheus.fluxcrate.registry.BlockEntityRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public class FluxCrateBlockEntity extends BlockEntity {
    private final DefaultedList<ItemStack> items = DefaultedList.ofSize(27, ItemStack.EMPTY);

    public FluxCrateBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.FLUX_CRATE_BE, pos, state);
    }

    public DefaultedList<ItemStack> getItems() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        for (ItemStack s : items)
            if (!s.isEmpty())
                return false;

        return true;
    }

    public ItemStack getStack(int slot) {
        if (slot < 0 || slot >= items.size())
            return ItemStack.EMPTY;

        return items.get(slot);
    }

    /** Define stack com validação e marca como sujo (para salvar). */
    public void setStack(int slot, @NotNull ItemStack stack) {
        if (slot < 0 || slot >= items.size())
            return;

        items.set(slot, stack);

        if (stack.getCount() > stack.getMaxCount())
            stack.setCount(stack.getMaxCount());

        markDirty();
    }

    /** Remove até 'amount' itens do slot. */
    public ItemStack removeStack(int slot, int amount) {
        if (slot < 0 || slot >= items.size() || amount <= 0)
            return ItemStack.EMPTY;

        ItemStack result = Inventories.splitStack(items, slot, amount);

        if (!result.isEmpty())
            markDirty();

        return result;
    }

    /** Remove tudo do slot. */
    public ItemStack removeStack(int slot) {
        if (slot < 0 || slot >= items.size()) return ItemStack.EMPTY;
        ItemStack result = items.get(slot);
        items.set(slot, ItemStack.EMPTY);
        markDirty();
        return result;
    }

    /** Salvar no mundo (NBT). */
    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        Inventories.writeNbt(nbt, items);
    }

    /** Carregar do mundo (NBT). */
    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        items.clear();
        Inventories.readNbt(nbt, items);
    }
}
