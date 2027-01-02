package com.fallenaeon.hyperionfixes.mixin;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.murong.lightsabers.force.ForceUserData;
import ru.murong.lightsabers.force.abilities.ForceAbility;
import ru.murong.lightsabers.force.abilities.GrabAbility;

@Mixin(value = GrabAbility.class, remap = false)
public abstract class GrabAbilityMixin {
    @Shadow(remap = false)
    public abstract boolean deactivate(LivingEntity caster, ForceUserData data);

    @Shadow(remap = false)
    public abstract Entity getGrabbedEntity(ForceUserData data);

    @Inject(
        method = "activate(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;Lru/murong/lightsabers/force/ForceUserData;)Z",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private void hyperion$guardActivate(LivingEntity caster, LivingEntity target, ForceUserData data, CallbackInfoReturnable<Boolean> cir) {
        if (caster == null || target == null) {
            return;
        }
        // Block grabbing while riding a mount or grabbing any entity that has a rider
        if (caster.m_20159_() || target.m_20160_()) {
            cir.setReturnValue(false);
            return;
        }
        // Allow grabbing other players unless the target is already channeling Force Grab
        ResourceLocation grabId = ((ForceAbility) (Object) this).getId();
        ForceUserData targetData = ForceUserData.get(target);
        if (targetData != null && targetData.isChanneling(grabId)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = "tick(Lnet/minecraft/world/entity/LivingEntity;Lru/murong/lightsabers/force/ForceUserData;)V",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private void hyperion$guardTick(LivingEntity caster, ForceUserData data, CallbackInfo ci) {
        Entity grabbed = this.getGrabbedEntity(data);
        if (grabbed == null) {
            return;
        }
        if (caster.m_20159_() || grabbed.m_20160_()) {
            this.deactivate(caster, data);
            ci.cancel();
            return;
        }
        if (grabbed instanceof LivingEntity targetLiving) {
            ResourceLocation grabId = ((ForceAbility) (Object) this).getId();
            ForceUserData targetData = ForceUserData.get(targetLiving);
            if (targetData != null && targetData.isChanneling(grabId)) {
                this.deactivate(caster, data);
                ci.cancel();
            }
        }
    }
}
