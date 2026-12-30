package dev.lumyrix.pinglessai.mixin;

import dev.lumyrix.pinglessai.config.PinglessConfig;
import dev.lumyrix.pinglessai.tracker.AttackCooldownTracker;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
abstract class AttackCooldownIndicatorMixin {

    @Inject(method = "getAttackStrengthScale", at = @At("RETURN"), cancellable = true)
    private void pinglessai$displayClientCooldown(float partialTick, CallbackInfoReturnable<Float> cir) {
        if (PinglessConfig.isEnabled()) {
            cir.setReturnValue(AttackCooldownTracker.observeVanilla(cir.getReturnValue(), partialTick));
        }
    }

    @Inject(method = "resetAttackStrengthTicker", at = @At("TAIL"))
    private void pinglessai$resetDisplayedCooldown(CallbackInfo ci) {
        if (PinglessConfig.isEnabled()) {
            AttackCooldownTracker.onAttack();
        }
    }
}
