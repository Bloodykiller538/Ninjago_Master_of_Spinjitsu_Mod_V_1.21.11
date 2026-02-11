package net.movvy.spinjitsu.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class MegaWeapon extends Item {
    public MegaWeapon(Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHit(stack, target, attacker);
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 120, 1));
        target.takeKnockback(0.8, attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
    }
}
