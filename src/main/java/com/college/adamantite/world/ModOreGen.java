package com.college.adamantite.world;

import com.college.adamantite.AdamantiteMod;
import com.college.adamantite.init.ModBlocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.registry.WorldGenRegistries;
import net.minecraft.world.gen.GenerationStage;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureSpreadConfig;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.minecraft.world.gen.placement.NoPlacementConfig;
import net.minecraft.world.gen.placement.Placement;
import net.minecraft.world.gen.placement.TopSolidRangeConfig;
import net.minecraftforge.event.world.BiomeLoadingEvent;

// Генерация адамантитовой руды в мире
public class ModOreGen {

    private static ConfiguredFeature<?, ?> adamantiteOre;

    // Описываем, КАК генерируется руда
    public static void registerOre() {
        adamantiteOre = Feature.ORE
                // заменяет камень (камень, гранит, диорит, андезит), жила до 3 блоков
                .withConfiguration(new OreFeatureConfig(
                        OreFeatureConfig.FillerBlockType.BASE_STONE_OVERWORLD,
                        ModBlocks.ADAMANTITE_ORE.get().getDefaultState(),
                        3))
                // высота от 5 до 16 (глубже алмазов)
                .withPlacement(Placement.RANGE.configure(new TopSolidRangeConfig(5, 0, 16)))
                // случайное место внутри чанка
                .withPlacement(Placement.SQUARE.configure(new NoPlacementConfig()))
                // 1 жила на чанк (у алмазов тоже 1)
                .withPlacement(Placement.COUNT.configure(new FeatureSpreadConfig(1)));

        Registry.register(WorldGenRegistries.CONFIGURED_FEATURE,
                new ResourceLocation(AdamantiteMod.MOD_ID, "adamantite_ore"), adamantiteOre);
    }

    // Вызывается для каждого биома: добавляем руду в список подземных руд
    public static void onBiomeLoad(BiomeLoadingEvent event) {
        if (adamantiteOre != null) {
            event.getGeneration().withFeature(GenerationStage.Decoration.UNDERGROUND_ORES, adamantiteOre);
        }
    }
}
