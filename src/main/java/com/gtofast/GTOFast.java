package com.gtofast;

import com.gtofast.config.GTOFastConfig;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

import java.util.Locale;
import java.util.Set;

@Mod(GTOFast.MOD_ID)
public class GTOFast {
    public static final String MOD_ID = "gtofast";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static final Set<String> GENERATOR_TYPES = Set.of(
        "combustion_generator", "gas_turbine", "steam_turbine", "plasma_generator",
        "thermal_generator", "semi_fluid_generator", "supercritical_steam_turbine",
        "rocket_engine", "large_boiler", "steam_boiler", "naquadah_reactor",
        "hyper_reactor", "advanced_hyper_reactor", "large_naquadah_reactor",
        "mana_garden", "annihilate_generator", "fuel_cell_energy_absorption",
        "fuel_cell_energy_transfer", "fuel_cell_energy_release", "space_elevator"
    );

    public GTOFast() {
        GTOFastConfig.load();
        GTOCutCornersBlocker.disablePatching();
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onServerStarting(ServerStartingEvent event) {
        GTOCutCornersBlocker.disablePatching();
    }

    public static boolean isGeneratorRecipeType(String name) {
        String normalized = name.toLowerCase(Locale.ROOT);
        for (String generator : GENERATOR_TYPES) {
            if (normalized.contains(generator)) return true;
        }
        return false;
    }
}
