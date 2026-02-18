package com.alex.dimblocker;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

@Mod(ModMain.MODID)
public class ModMain {

  public static final String MODID = "dimblocker";
  public static final Logger LOGGER = LogUtils.getLogger();

  public ModMain(IEventBus modEventBus, ModContainer modContainer) {
    // Registrar configuración COMMON (genera dimblocker-common.toml)
    modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

    // Registrar el handler de bloqueo de dimensiones en el event bus del juego
    NeoForge.EVENT_BUS.register(new DimensionEventHandler());
    NeoForge.EVENT_BUS.register(new ModCommandHandler());

    LOGGER.info("DimBlocker cargado correctamente.");
  }

  public static boolean reloadCommonConfig() {
    return Config.reload();
  }
}
