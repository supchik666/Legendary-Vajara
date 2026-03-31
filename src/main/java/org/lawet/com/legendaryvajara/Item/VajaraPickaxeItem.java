package org.lawet.com.legendaryvajara.Item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.level.BlockEvent;
import org.jetbrains.annotations.Nullable;
import org.lawet.com.legendaryvajara.misc.Energy;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import java.util.List;
;

import java.awt.*;
import java.util.List;
import java.util.Map;

public class VajaraPickaxeItem extends PickaxeItem {
    public VajaraPickaxeItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        if (slot == EquipmentSlot.MAINHAND && new Energy(stack).getEnergyStored() == 0) {
            return ImmutableMultimap.of();
        }
        return super.getAttributeModifiers(slot, stack);
    }




    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.BLOCK_FORTUNE
                || enchantment == Enchantments.SILK_TOUCH;
    }
@Override
public void onCraftedBy(ItemStack stack, Level level, Player player){
int setEnergy = new Energy(stack).setEnergy(1_000_000);
}
@Override
public void appendHoverText(ItemStack stack , Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
    int stored = new Energy(stack).getEnergyStored();
    tooltipComponents.add(Component.literal("FE: " + stored ).withStyle(style -> style.withColor(0x00AAFF)));

}



    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state){
        if (new Energy(stack).getEnergyStored()>0){
            return Float.MAX_VALUE;
        }
        return 0.0f;
    }
    @Override
    public boolean isBarVisible(ItemStack stack){
        return true;
    }
    @Override
    public  int getBarWidth(ItemStack stack){
        return (int)(13.0 *new Energy(stack).getEnergyStored()/1000000);
    }
    @Override
    public int getBarColor(ItemStack stack){
        return 0x00AAFF;
    }

    @Override
    public @Nullable ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
      Energy energy = new Energy(stack);
      LazyOptional<Energy> LazyEnegry = LazyOptional.of(() -> energy);
      return new ICapabilityProvider(){
          @Override
          public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
              if(cap == ForgeCapabilities.ENERGY){
                  return LazyEnegry.cast();
              }
              return LazyOptional.empty();
          }
      };

    }
   ;
    public boolean canAttackBlock(ItemStack stack, BlockState state, Player player) {
        return new Energy(stack).getEnergyStored() > 0;
    }



}
