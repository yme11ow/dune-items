package com.yusufali.duneitems;

import com.yusufali.duneitems.registry.ModCreativeTabs;
import com.yusufali.duneitems.registry.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(DuneItems.MODID)
public class DuneItems {
    public static final String MODID = "duneitems";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DuneItems(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
