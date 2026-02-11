package net.movvy.spinjitsu.util;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.movvy.spinjitsu.SpinjitsuMasters;

public final class ModTags {
    private ModTags() {
    }

    public static final class Items {
        public static final TagKey<Item> FIRE_REPAIR = of("fire_repair_materials");
        public static final TagKey<Item> LIGHTNING_REPAIR = of("lightning_repair_materials");
        public static final TagKey<Item> QUAKE_REPAIR = of("quake_repair_materials");
        public static final TagKey<Item> ICE_REPAIR = of("ice_repair_materials");
        public static final TagKey<Item> MEGA_REPAIR = of("mega_repair_materials");

        private Items() {
        }

        private static TagKey<Item> of(String path) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(SpinjitsuMasters.MOD_ID, path));
        }
    }
}
