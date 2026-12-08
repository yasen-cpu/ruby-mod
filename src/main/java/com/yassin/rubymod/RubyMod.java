package com.yassin.rubymod;

import com.mojang.logging.LogUtils;
import com.yassin.rubymod.block.ModBlocks;
import com.yassin.rubymod.item.ModCreativeTab;
import com.yassin.rubymod.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(RubyMod.MOD_ID)
public class RubyMod {

    public static final String MOD_ID = "rubymod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public RubyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(bus);
        ModBlocks.register(bus);
        ModCreativeTab.register(bus);

        LOGGER.info("Ruby Mod loaded.");
    }
}
