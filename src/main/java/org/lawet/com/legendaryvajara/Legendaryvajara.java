package org.lawet.com.legendaryvajara;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.lawet.com.legendaryvajara.Item.ModItems;
import org.lawet.com.legendaryvajara.Item.VajaraPickaxeItem;
import org.lawet.com.legendaryvajara.misc.ModToolTiers;
import org.slf4j.Logger;
import java.util.Map;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Legendaryvajara.MOD_ID)
public class Legendaryvajara {

    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "legendaryvajara";

    public Legendaryvajara() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }


    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.VAJARA);
        }
    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event){
        Player player = event.getPlayer();
        ItemStack held = player.getMainHandItem();

        if (!(held.getItem() instanceof VajaraPickaxeItem)) return;

        held.getCapability(ForgeCapabilities.ENERGY).ifPresent(energy -> {
            if (energy.getEnergyStored() == 0) return;

            if (player.isCrouching()) {
                EnchantmentHelper.setEnchantments(Map.of(Enchantments.SILK_TOUCH, 1), held);
            } else {
                EnchantmentHelper.setEnchantments(Map.of(Enchantments.BLOCK_FORTUNE, 3), held);
            }

            energy.extractEnergy(500, false);
        });
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
