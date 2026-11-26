package com.college.adamantite.init;

import com.college.adamantite.AdamantiteMod;
import com.college.adamantite.block.DynamiteBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

// Здесь регистрируются все блоки мода
public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, AdamantiteMod.MOD_ID);

    // Адамантитовая руда.
    // Прочность как у древних обломков (50), добывается только незеритовой киркой (уровень 4).
    public static final RegistryObject<Block> ADAMANTITE_ORE = BLOCKS.register("adamantite_ore",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK)
                    .hardnessAndResistance(50.0F, 1200.0F)
                    .harvestTool(ToolType.PICKAXE)
                    .harvestLevel(4)
                    .setRequiresTool()
                    .sound(SoundType.STONE)));

    // Мощный динамит: сила взрыва 10 (обычный TNT - 4)
    public static final RegistryObject<Block> POWER_DYNAMITE = BLOCKS.register("power_dynamite",
            () -> new DynamiteBlock(10.0F, false));

    // Огненный динамит: сила взрыва 7 и поджигает всё вокруг
    public static final RegistryObject<Block> FIRE_DYNAMITE = BLOCKS.register("fire_dynamite",
            () -> new DynamiteBlock(7.0F, true));
}
