package com.college.adamantite;

import com.college.adamantite.init.ModBlocks;
import com.college.adamantite.init.ModItems;
import com.college.adamantite.world.ModOreGen;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// Главный класс мода. Forge находит его по аннотации @Mod.
@Mod(AdamantiteMod.MOD_ID)
public class AdamantiteMod {

    // Уникальный идентификатор мода (должен совпадать с modId в mods.toml)
    public static final String MOD_ID = "adamantite";

    // Своя вкладка в творческом инвентаре, иконка - адамантитовый слиток
    public static final ItemGroup TAB = new ItemGroup("adamantite") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTITE_INGOT.get());
        }
    };

    public AdamantiteMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Регистрируем все блоки и предметы мода
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);

        // Когда игра загрузится - регистрируем генерацию руды
        modBus.addListener(this::setup);

        // Когда загружается биом - добавляем в него нашу руду
        MinecraftForge.EVENT_BUS.addListener(ModOreGen::onBiomeLoad);
    }

    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModOreGen::registerOre);
    }
}
