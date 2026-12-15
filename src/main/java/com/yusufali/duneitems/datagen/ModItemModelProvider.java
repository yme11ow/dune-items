package com.yusufali.duneitems.datagen;

import com.yusufali.duneitems.DuneItems;
import com.yusufali.duneitems.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.SwordItem;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DuneItems.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        handheldItem(ModItems.CRYSKNIFE.get());
        handheldItem(ModItems.ATREIDES_SWORD.get());
        handheldItem(ModItems.ATREIDES_KNIFE.get());
        handheldItem(ModItems.SARDAUKAR_BLADE.get());
        handheldItem(ModItems.SARDAUKAR_KNIFE.get());
        handheldItem(ModItems.HARKONNEN_BLADE.get());
        handheldItem(ModItems.HARKONNEN_KNIFE.get());
        basicItem(ModItems.SPICE.get());

        basicItem(ModItems.ATREIDES_HELMET.get());
        basicItem(ModItems.ATREIDES_CHESTPLATE.get());
        basicItem(ModItems.ATREIDES_LEGGINGS.get());
        basicItem(ModItems.ATREIDES_BOOTS.get());
    }
}
