package com.yusufali.duneitems.registry;

import com.yusufali.duneitems.DuneItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(DuneItems.MODID);

    public static final DeferredItem<SwordItem> CRYSKNIFE =
            ITEMS.register("crysknife", () -> new SwordItem(
                    Tiers.DIAMOND, new Item.Properties().attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND, 3, -0.7f)
                )
            ));
    public static final DeferredItem<Item> SPICE =
            ITEMS.register("spice", () -> new Item(new Item.Properties()));
    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
