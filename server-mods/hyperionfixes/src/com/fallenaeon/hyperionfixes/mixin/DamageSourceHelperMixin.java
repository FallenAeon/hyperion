package com.fallenaeon.hyperionfixes.mixin;

import artifacts.util.DamageSourceHelper;
import com.fallenaeon.hyperionfixes.PointBlankShotContext;
import com.vicmatskiv.pointblank.item.ItemDamageSource;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = DamageSourceHelper.class, remap = false)
public abstract class DamageSourceHelperMixin {
    @Inject(
        method = "isMeleeAttack(Lnet/minecraft/world/damagesource/DamageSource;)Z",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private static void hyperion$excludePointBlankShots(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (PointBlankShotContext.isInShot() || source instanceof ItemDamageSource) {
            cir.setReturnValue(false);
        }
    }
}
