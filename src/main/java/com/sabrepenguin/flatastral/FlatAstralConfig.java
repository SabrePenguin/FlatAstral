package com.sabrepenguin.flatastral;

import com.sabrepotato.flatastral.Tags;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Config(modid = Tags.MODID)
public class FlatAstralConfig {

    @Config.Name("Increased Height")
    @Config.Comment("Raises the height of the Ancient Shrine by the amount given")
    @Config.RangeInt(min = 4, max = 240)
    public static int raisedAmount = 4;

    @Mod.EventBusSubscriber(value = Side.CLIENT, modid = Tags.MODID)
    private static class EventHandler {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
            if (event.getModID().equals(Tags.MODID)) {
                ConfigManager.sync(Tags.MODID, Config.Type.INSTANCE);
            }
        }
    }
}
