package me.callahandev.jumpresetindicator.client.mixin;

import me.callahandev.jumpresetindicator.client.JumpresetClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static me.callahandev.jumpresetindicator.client.JumpresetClient.mc;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
  @Shadow
  public int hurtTime;

  @Inject(at = @At("HEAD"), method = "jump")
  private void jump(CallbackInfo info) {
    if ((Object) this == mc.player) {
      MinecraftClient mc = MinecraftClient.getInstance();

      if ((Object) this == mc.player) {
        JumpresetClient.jumpAge = mc.player.age;
        JumpresetClient.lastModTime = System.currentTimeMillis();
      }
    }
  }

  @Inject(at = @At("HEAD"), method = "onDamaged")
  private void onDamage(CallbackInfo info) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if ((Object) this == mc.player) {
      JumpresetClient.hurtAge = mc.player.age;
    }
  }
}