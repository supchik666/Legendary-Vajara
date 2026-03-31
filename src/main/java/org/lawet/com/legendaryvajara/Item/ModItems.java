package org.lawet.com.legendaryvajara.Item;

import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.lawet.com.legendaryvajara.Legendaryvajara;
import org.lawet.com.legendaryvajara.misc.Energy;
import org.lawet.com.legendaryvajara.misc.ModToolTiers;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Legendaryvajara.MOD_ID);

    public static final RegistryObject<Item> VAJARA = ITEMS.register("vajara", () -> new VajaraPickaxeItem(ModToolTiers.VAJARA, 1, -2.8F, new Item.Properties().rarity(Rarity.UNCOMMON)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
