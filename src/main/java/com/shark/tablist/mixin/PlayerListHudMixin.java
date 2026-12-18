package com.shark.tablist.mixin;

import com.shark.tablist.SharkTabListMod;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerListHud.class)
public class PlayerListHudMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void shrinkTabList(DrawContext ctx, int scaledWindowWidth, Scoreboard scoreboard,
                               ScoreboardObjective objective, CallbackInfo ci) {
        if (!SharkTabListMod.enabled) return;
        ctx.getMatrices().push();
        ctx.getMatrices().scale(SharkTabListMod.scale, SharkTabListMod.scale, 1.0f);
        // Geser ke kiri-atas sedikit biar tetap di tengah layar setelah di-scale
        ctx.getMatrices().translate(
            (ctx.getScaledWidth() / SharkTabListMod.scale - ctx.getScaledWidth()) / 2.0f,
            0.0f,
            0.0f
        );
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void restoreTabList(DrawContext ctx, int scaledWindowWidth, Scoreboard scoreboard,
                                ScoreboardObjective objective, CallbackInfo ci) {
        if (!SharkTabListMod.enabled) return;
        ctx.getMatrices().pop();
    }
}
