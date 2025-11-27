package net.hush0k.titanmod.item;

import net.hush0k.titanmod.TitanMod;
import net.hush0k.titanmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import oshi.software.os.mac.MacInternetProtocolStats;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TitanMod.MOD_ID);


    public static void register(IEventBus bus) {
        CREATIVE_MOD_TABS.register(bus);
    }

    public static final RegistryObject<CreativeModeTab> TITAN_ITEMS_TAB = CREATIVE_MOD_TABS.register("titan_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TITAN_ITEM.get()))
                    .title(Component.translatable("creativetab.titanmod.titan_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.TITAN_ITEM.get());
                        output.accept(ModItems.RAW_TITAN_ITEM.get());
                        output.accept(ModItems.BRICK_ITEM.get());
                    }).build());


    public static final RegistryObject<CreativeModeTab> TITAN_BLOCKS_TAB = CREATIVE_MOD_TABS.register("titan_block_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.TITANIUM_BLOCK.get()))
                    .withTabsBefore(TITAN_ITEMS_TAB.getId())
                    .title(Component.translatable("creativetab.titanmod.titan_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.TITANIUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_TITANIUM_BLOCK.get());
                        output.accept(ModBlocks.SNOW_TNT.get());
                        output.accept(ModBlocks.MAGIC_HOUSE.get());
                    }).build());

}
