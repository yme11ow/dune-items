package com.yusufali.duneitems.registry;

import com.yusufali.duneitems.DuneItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

//ALL WEAPON STATS ARE TEMORARY, CHANGE/BALANCE THEM LATER
public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(DuneItems.MODID);

    public static final DeferredItem<SwordItem> CRYSKNIFE =
            ITEMS.register("crysknife", () -> new SwordItem(
                    Tiers.DIAMOND, new Item.Properties().attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND, 3, -0.7f)
                )
            ));
    public static final DeferredItem<SwordItem> ATREIDES_SWORD = // change/balance stats later
            ITEMS.register("atreides_sword", () -> new SwordItem(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 3, -2.5f)
                )
            ));
    public static final DeferredItem<SwordItem> ATREIDES_KNIFE =
            ITEMS.register("atreides_knife", ()-> new SwordItem(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 2,-0.7f)
                    )
            ));
    public static final DeferredItem<SwordItem> SARDAUKAR_BLADE =
            ITEMS.register("sardaukar_blade", () -> new SwordItem(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 2, -2.0f)
                )
            ));
    public static final DeferredItem<Item> SPICE =
            ITEMS.register("spice", () -> new Item(new Item.Properties()));
    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
