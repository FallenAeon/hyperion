package com.fallenaeon.hyperionfixes.mixin;

import com.fallenaeon.hyperionfixes.PointBlankShotContext;
import com.vicmatskiv.pointblank.item.HurtingItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = HurtingItem.class, remap = false)
public abstract class HurtingItemMixin {
    @Inject(
        method = "hurtEntity(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/phys/EntityHitResult;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)F",
        at = @At("HEAD"),
        remap = false
    )
    private void hyperion$enterShot(LivingEntity player, EntityHitResult hit, Entity projectile, ItemStack itemStack, CallbackInfoReturnable<Float> cir) {
        PointBlankShotContext.enter();
    }

    @Inject(
        method = "hurtEntity(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/phys/EntityHitResult;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)F",
        at = @At("RETURN"),
        remap = false
    )
    private void hyperion$exitShot(LivingEntity player, EntityHitResult hit, Entity projectile, ItemStack itemStack, CallbackInfoReturnable<Float> cir) {
        PointBlankShotContext.exit();
    }
}
