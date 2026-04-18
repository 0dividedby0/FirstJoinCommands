package com.dividedby0.firstjoincommands;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(FirstJoinCommandsMod.MODID)
public class FirstJoinCommandsMod {
    public static final String MODID = "firstjoincommands";

    @SuppressWarnings("removal")
    public FirstJoinCommandsMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, FirstJoinCommandsConfig.SPEC);
        FirstJoinCommandHandler.init();
    }
}
