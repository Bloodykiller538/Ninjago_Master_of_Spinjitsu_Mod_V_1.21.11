package net.movvy.spinjitsu.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.movvy.spinjitsu.SpinjitsuMasters;
import net.movvy.spinjitsu.item.custom.MegaWeapon;
import net.movvy.spinjitsu.item.custom.NunchucksOfLightning;
import net.movvy.spinjitsu.item.custom.ScytheOfQuakes;
import net.movvy.spinjitsu.item.custom.ShurikensOfIce;
import net.movvy.spinjitsu.item.custom.SwordOfFire;

public final class ModItems {
    public static final Item SWORD_OF_FIRE = registerItem(
            "sword_of_fire",
            new SwordOfFire(new Item.Settings().sword(ModToolMaterials.FIRE, 4.0F, -2.4F))
    );

    public static final Item NUNCHUCKS_OF_LIGHTNING = registerItem(
            "nunchucks_of_lightning",
            new NunchucksOfLightning(new Item.Settings().sword(ModToolMaterials.LIGHTNING, 2.5F, -1.6F))
    );

    public static final Item SCYTHE_OF_QUAKES = registerItem(
            "scythe_of_quakes",
            new ScytheOfQuakes(new Item.Settings().sword(ModToolMaterials.QUAKE, 6.0F, -2.9F))
    );

    public static final Item SHURIKENS_OF_ICE = registerItem(
            "shurikens_of_ice",
            new ShurikensOfIce(new Item.Settings()
                    .maxCount(1)
                    .maxDamage(ModToolMaterials.ICE.durability())
                    .enchantable(ModToolMaterials.ICE.enchantmentValue()))
    );

    public static final Item MEGA_WEAPON = registerItem(
            "mega_weapon",
            new MegaWeapon(new Item.Settings().sword(ModToolMaterials.MEGA, 8.0F, -2.8F))
    );

    private ModItems() {
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(SpinjitsuMasters.MOD_ID, name), item);
    }

    public static void registerModItems() {
        ShurikensOfIce.registerEvents(SHURIKENS_OF_ICE);
        SpinjitsuMasters.LOGGER.info("Registering ModItems for {}", SpinjitsuMasters.MOD_ID);
    }
}
