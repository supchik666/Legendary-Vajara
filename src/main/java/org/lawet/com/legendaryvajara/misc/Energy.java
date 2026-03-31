package org.lawet.com.legendaryvajara.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;

public class Energy implements IEnergyStorage {

    private static final String NBT_KEY = "VajaraFE";
    private static final int CAPACITY = 1_000_000;

    private final ItemStack stack;

    public Energy(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int stored = getEnergyStored();
        int accepted = Math.min(maxReceive, CAPACITY - stored);
        if (!simulate) {
            setEnergy(stored + accepted);
        }
        return accepted;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int stored = getEnergyStored();
        int drained = Math.min(maxExtract, stored);
        if (!simulate) {
            setEnergy(stored - drained);
        }
        return drained;
    }

    @Override
    public int getEnergyStored() {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(NBT_KEY);
    }

    @Override
    public int getMaxEnergyStored() {
        return CAPACITY;
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    public int setEnergy(int amount) {
        stack.getOrCreateTag().putInt(NBT_KEY, amount);
        return amount;
    }
}
