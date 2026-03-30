package me.callahandev.jumpresetindicator.client;

import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.ColorHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JumpresetClient implements ClientModInitializer {
  public static final MinecraftClient mc = MinecraftClient.getInstance();
  public static final Logger LOGGER = LoggerFactory.getLogger("jump-reset-indicator");
  public static int hurtAge, jumpAge;
  public static long lastModTime;

  @Override
  public void onInitializeClient() {
    HudRenderCallback.EVENT.register((e, t) -> renderWidget(e));
    LOGGER.info("JumpResetIndicator | Sootysplash was here");
    me.shedaniel.autoconfig.AutoConfig.register(ConfigJR.class, GsonConfigSerializer::new);
  }

  private void renderWidget(DrawContext context) {
    ConfigJR configJR = ConfigJR.getInstance();

    if (!configJR.enabled)
      return;

    String diff = "No Jump";
    if (lastModTime + 2500 <= System.currentTimeMillis() || Math.abs(jumpAge - hurtAge) >= configJR.ticks)
      diff = "No Jump";
    else if (jumpAge == hurtAge + 1) diff = "Perfect!";
    else if (hurtAge + 1 < jumpAge) diff = "Late: ".concat(String.valueOf(jumpAge - hurtAge + 1)).concat(" Tick");
    else if (hurtAge + 1 > jumpAge) diff = "Early: ".concat(String.valueOf(hurtAge + 1 - jumpAge)).concat(" Tick");

    int alpha = 50;
    int x = configJR.x;
    int y = configJR.y;
    int xOffset = 80;
    int yOffset = 20;

    if (configJR.background) {

      context.fill(
              x,
              y - yOffset,
              x + xOffset,
              y,
              ColorHelper.getArgb(alpha, 0, 0, 0)
      );

    }

    context.drawCenteredTextWithShadow(mc.textRenderer, diff, (int) (x + (xOffset / 2f)), (int) (y - (yOffset / 1.5f)), 0xFFFFFFFF);}
}
