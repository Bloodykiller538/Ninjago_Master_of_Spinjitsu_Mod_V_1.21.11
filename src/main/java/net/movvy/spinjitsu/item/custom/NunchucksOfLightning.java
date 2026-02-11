package net.movvy.spinjitsu.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class NunchucksOfLightning extends Item {
    public NunchucksOfLightning(Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHit(stack, target, attacker);
        target.timeUntilRegen = 0;
    }
}
