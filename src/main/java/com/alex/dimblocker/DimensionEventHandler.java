package com.alex.dimblocker;

import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;

public class DimensionEventHandler {

  private static final Component BLOCKED_MESSAGE = Component.literal(
      "Esta dimensión está bloqueada por el administrador");

  @SubscribeEvent
  public void onEntityTravel(EntityTravelToDimensionEvent event) {
    if (event.getEntity().level().isClientSide()) {
      return;
    }

    ResourceKey<Level> destination = event.getDimension();
    if (Level.NETHER.equals(destination) && !Config.ALLOW_NETHER.get()) {
      cancelTravel(event);
      return;
    }

    if (Level.END.equals(destination) && !Config.ALLOW_END.get()) {
      cancelTravel(event);
    }
  }

  private void cancelTravel(EntityTravelToDimensionEvent event) {
    event.setCanceled(true);

    if (event.getEntity() instanceof ServerPlayer player) {
      player.sendSystemMessage(BLOCKED_MESSAGE);
    }
  }
}
