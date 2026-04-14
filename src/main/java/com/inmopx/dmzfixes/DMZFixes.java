package com.inmopx.dmzfixes;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(DMZFixes.MOD_ID)
public class DMZFixes {

    public static final String MOD_ID = "dmzfixes";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public DMZFixes() {
        LOGGER.info("[DMZFixes] Cargado correctamente. Fixes de DragonMineZ 2.0.4 aplicados.");
    }
}