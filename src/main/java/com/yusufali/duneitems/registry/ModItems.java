package com.yusufali.duneitems.registry;

import com.yusufali.duneitems.DuneItems;
import com.yusufali.duneitems.item.ModArmorMaterials;
import com.yusufali.duneitems.item.weapon.Knife;
import com.yusufali.duneitems.item.weapon.MeleeWeapon;
import net.minecraft.world.item.ArmorItem;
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
            ITEMS.register("crysknife", () -> new MeleeWeapon(
                    Tiers.DIAMOND, new Item.Properties().attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND, 4, -0.5f)
                ), 0.35
            ));
    public static final DeferredItem<SwordItem> ATREIDES_SWORD = // change/balance stats later
            ITEMS.register("atreides_sword", () -> new MeleeWeapon(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 5, -2.3f)
                ), 0.25
            ));
    public static final DeferredItem<SwordItem> ATREIDES_KNIFE =
            ITEMS.register("atreides_knife", ()-> new Knife(
                    Tiers.IRON, new Item.Properties().attributes(
                            Knife.createAttributes(Tiers.IRON, 3,-1.0f, -2.0f)
                    ), 0.3
            ));
    public static final DeferredItem<SwordItem> SARDAUKAR_BLADE =
            ITEMS.register("sardaukar_blade", () -> new MeleeWeapon(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 3, -2.0f)
                ), 0.25
            ));
    public static final DeferredItem<SwordItem> SARDAUKAR_KNIFE = // ****
            ITEMS.register("sardaukar_knife", () -> new Knife(
                    Tiers.IRON, new Item.Properties().attributes(
                            Knife.createAttributes(Tiers.IRON, 2, -0.7f, -2.0f)
                ), 0.3
            ));
    public static final DeferredItem<SwordItem> HARKONNEN_BLADE =
            ITEMS.register("harkonnen_blade", () -> new MeleeWeapon(
                    Tiers.IRON, new Item.Properties().attributes(
                            SwordItem.createAttributes(Tiers.IRON, 6, -2.5f)
                ), 0.25
            ));
    public static final DeferredItem<SwordItem> HARKONNEN_KNIFE =
            ITEMS.register("harkonnen_knife", () -> new Knife(
                    Tiers.IRON, new Item.Properties().attributes(
                            Knife.createAttributes(Tiers.IRON, 4, -1.0f, -2.0f)
                ), 0.3
            ));
    public static final DeferredItem<Item> SPICE =
            ITEMS.register("spice", () -> new Item(new Item.Properties()));

    public static final DeferredItem<ArmorItem> ATREIDES_HELMET =
            ITEMS.register("atreides_helmet", () -> new ArmorItem(ModArmorMaterials.ATREIDES_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(19))));
    public static final DeferredItem<ArmorItem> ATREIDES_CHESTPLATE =
            ITEMS.register("atreides_chestplate", () -> new ArmorItem(ModArmorMaterials.ATREIDES_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(19))));
    public static final DeferredItem<ArmorItem> ATREIDES_LEGGINGS =
            ITEMS.register("atreides_leggings", () -> new ArmorItem(ModArmorMaterials.ATREIDES_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(19))));
    public static final DeferredItem<ArmorItem> ATREIDES_BOOTS =
            ITEMS.register("atreides_boots", () -> new ArmorItem(ModArmorMaterials.ATREIDES_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(19))));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
