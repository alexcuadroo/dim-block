package com.alex.dimblocker;

import com.mojang.brigadier.Command;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class ModCommandHandler {

  private static final Component RELOAD_OK = Component.literal("Config recargada.");
  private static final Component RELOAD_FAIL = Component.literal("No se pudo recargar la config.");

  @SubscribeEvent
  public void onRegisterCommands(RegisterCommandsEvent event) {
    event.getDispatcher().register(
        Commands.literal("dimblocker")
            .requires(source -> source.hasPermission(2))
            .then(Commands.literal("reload")
                .executes(context -> reloadConfig(context.getSource()))));
  }

  private int reloadConfig(CommandSourceStack source) {
    boolean ok = ModMain.reloadCommonConfig();
    source.sendSuccess(() -> ok ? RELOAD_OK : RELOAD_FAIL, true);
    return ok ? Command.SINGLE_SUCCESS : 0;
  }
}
