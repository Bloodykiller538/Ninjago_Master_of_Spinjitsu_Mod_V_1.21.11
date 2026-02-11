package net.movvy.spinjitsu.item;

import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.movvy.spinjitsu.util.ModTags;

public final class ModToolMaterials {
    public static final ToolMaterial FIRE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            420,
            7.5F,
            3.0F,
            20,
            ModTags.Items.FIRE_REPAIR
    );

    public static final ToolMaterial LIGHTNING = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            500,
            8.5F,
            3.5F,
            22,
            ModTags.Items.LIGHTNING_REPAIR
    );

    public static final ToolMaterial QUAKE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            900,
            6.0F,
            5.0F,
            16,
            ModTags.Items.QUAKE_REPAIR
    );

    public static final ToolMaterial ICE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            700,
            7.0F,
            4.0F,
            24,
            ModTags.Items.ICE_REPAIR
    );

    public static final ToolMaterial MEGA = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2031,
            9.5F,
            7.0F,
            30,
            ModTags.Items.MEGA_REPAIR
    );

    private ModToolMaterials() {
    }
}
