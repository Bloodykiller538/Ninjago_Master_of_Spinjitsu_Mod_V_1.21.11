package net.movvy.spinjitsu.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.movvy.spinjitsu.SpinjitsuMasters;

public class ModItemGroups {
    public static final ItemGroup NINJAGO_WEAPONS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(SpinjitsuMasters.MOD_ID, "ninjago_weapons"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.SWORD_OF_FIRE))
                    .displayName(Text.translatable("itemgroup.spinjitsu.ninjago_weapons"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.SWORD_OF_FIRE);
                        entries.add(ModItems.SCYTHE_OF_QUAKES);
                        entries.add(ModItems.NUNCHUCKS_OF_LIGHTNING);
                        entries.add(ModItems.SHURIKENS_OF_ICE);
                        entries.add(ModItems.MEGA_WEAPON);
                    })
                    .build());

    public static void registerModGroups() {
        SpinjitsuMasters.LOGGER.info("Registering Mod Groups for " + SpinjitsuMasters.MOD_ID);
    }
}
