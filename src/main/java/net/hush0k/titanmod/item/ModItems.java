package net.hush0k.titanmod.item;

import net.hush0k.titanmod.TitanMod;
import net.hush0k.titanmod.item.custom.BrickItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TitanMod.MOD_ID);

    public static final RegistryObject<Item> TITAN_ITEM = ITEMS.register("titan_item",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_TITAN_ITEM = ITEMS.register("raw_titan_item",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRICK_ITEM = ITEMS.register("brick",
            () -> new BrickItem(new Item.Properties().durability(32)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
