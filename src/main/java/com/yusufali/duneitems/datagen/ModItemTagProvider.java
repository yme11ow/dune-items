package com.yusufali.duneitems.datagen;

import com.yusufali.duneitems.DuneItems;
import com.yusufali.duneitems.registry.ModItems;
import com.yusufali.duneitems.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, DuneItems.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // tag(ModTags.Items.TRANSFORMABLE_ITEMS);
        tag(ModTags.Items.ARRAKIS_WEAPONS)
                .add(ModItems.CRYSKNIFE.get())
                .add(ModItems.ATREIDES_SWORD.get())
                .add(ModItems.ATREIDES_KNIFE.get())
                .add(ModItems.SARDAUKAR_BLADE.get())
                .add(ModItems.SARDAUKAR_KNIFE.get())
                .add(ModItems.HARKONNEN_BLADE.get())
                .add(ModItems.SARDAUKAR_KNIFE.get());
    }
}
