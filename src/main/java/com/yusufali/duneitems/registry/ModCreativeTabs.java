package com.yusufali.duneitems.registry;

import com.yusufali.duneitems.DuneItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DuneItems.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> WEAPONS = TABS.register("weapons",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.duneitems.weapons"))
                    .icon(() -> ModItems.CRYSKNIFE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.CRYSKNIFE.get());
                        output.accept(ModItems.ATREIDES_SWORD.get());
                        output.accept(ModItems.ATREIDES_KNIFE.get());
                        output.accept(ModItems.SARDAUKAR_BLADE.get());
                        output.accept(ModItems.SARDAUKAR_KNIFE.get());
                        output.accept(ModItems.HARKONNEN_BLADE.get());
                        output.accept(ModItems.HARKONNEN_KNIFE.get());

                        output.accept(ModItems.ATREIDES_HELMET.get());
                        output.accept(ModItems.ATREIDES_CHESTPLATE.get());
                        output.accept(ModItems.ATREIDES_LEGGINGS.get());
                        output.accept(ModItems.ATREIDES_BOOTS.get());
                    })
                    .build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RESOURCES = TABS.register("resources",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.duneitems.resources"))
                    .icon(() -> ModItems.SPICE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.SPICE.get());
                    })
                    .build());
    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
