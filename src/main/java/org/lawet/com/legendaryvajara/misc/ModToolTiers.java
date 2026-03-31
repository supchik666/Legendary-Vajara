package org.lawet.com.legendaryvajara.misc;



import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;


public class ModToolTiers {
    public static final Tier VAJARA = new Tier() {
        @Override
        public int getUses() {
            return -1;
        }


        @Override
        public float getSpeed() {
            return Float.MAX_VALUE;
        }

        @Override
        public float getAttackDamageBonus() {
            return 22;
        }

        @Override
        public int getLevel() {
            return Integer.MAX_VALUE;
        }

        @Override
        public int getEnchantmentValue() {
            return 10;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.of(Items.REDSTONE_BLOCK);
        }




    };


}
