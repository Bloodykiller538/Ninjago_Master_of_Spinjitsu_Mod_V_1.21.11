package net.movvy.spinjitsu.item.custom;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;

public class ShurikensOfIce extends TridentItem {
    private static final int FREEZE_TICKS = 200;
    private static final int AUTO_LOYALTY_LEVEL = 3;
    private static boolean eventsRegistered;

    public ShurikensOfIce(Item.Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHit(stack, target, attacker);
        target.setFrozenTicks(Math.max(target.getFrozenTicks(), FREEZE_TICKS));
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        super.inventoryTick(stack, world, entity, slot);
        ensureLoyalty(stack, world);
    }

    public static void registerEvents(Item shurikensItem) {
        if (eventsRegistered) {
            return;
        }

        ServerLivingEntityEvents.AFTER_DAMAGE.register((target, source, baseDamageTaken, damageTaken, blocked) ->
                applyThrownShurikenFreeze(target, source, blocked, shurikensItem));
        eventsRegistered = true;
    }

    private void ensureLoyalty(ItemStack stack, ServerWorld world) {
        RegistryEntry<Enchantment> loyalty = world.getRegistryManager()
                .getOrThrow(RegistryKeys.ENCHANTMENT)
                .getEntry(world.getRegistryManager()
                        .getOrThrow(RegistryKeys.ENCHANTMENT)
                        .getValueOrThrow(Enchantments.LOYALTY));

        if (EnchantmentHelper.getLevel(loyalty, stack) < AUTO_LOYALTY_LEVEL) {
            stack.addEnchantment(loyalty, AUTO_LOYALTY_LEVEL);
        }
    }

    private static void applyThrownShurikenFreeze(LivingEntity target, DamageSource source,
                                                   boolean blocked, Item shurikensItem) {
        if (blocked) {
            return;
        }

        if (source.getSource() instanceof TridentEntity tridentEntity) {
            ItemStack stack = tridentEntity.getItemStack();
            if (stack.isOf(shurikensItem)) {
                target.setFrozenTicks(Math.max(target.getFrozenTicks(), FREEZE_TICKS));
            }
        }
    }
}
