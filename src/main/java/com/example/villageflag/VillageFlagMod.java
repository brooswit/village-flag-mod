package com.example.villageflag;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(VillageFlagMod.MODID)
public class VillageFlagMod {
    public static final String MODID = "villageflag";
    private static final Logger LOGGER = LogManager.getLogger();

    public VillageFlagMod() {
        LOGGER.info("Village Flag Mod initialized");
    }
}
