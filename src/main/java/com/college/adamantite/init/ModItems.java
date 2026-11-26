package com.college.adamantite.init;

import com.college.adamantite.AdamantiteMod;
import com.college.adamantite.material.AdamantiteArmorMaterial;
import com.college.adamantite.material.AdamantiteTier;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.*;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

// Здесь регистрируются все предметы мода
public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AdamantiteMod.MOD_ID);

    // Общие свойства всех предметов: лежат в нашей вкладке творческого режима
    private static Item.Properties props() {
        return new Item.Properties().group(AdamantiteMod.TAB);
    }

    // ---------- Слиток ----------
    public static final RegistryObject<Item> ADAMANTITE_INGOT = ITEMS.register("adamantite_ingot",
            () -> new Item(props()));

    // ---------- Оружие и инструменты ----------
    // Числа: (материал, доп. урон, скорость атаки) - как у ванильных незеритовых
    public static final RegistryObject<Item> ADAMANTITE_SWORD = ITEMS.register("adamantite_sword",
            () -> new SwordItem(AdamantiteTier.INSTANCE, 3, -2.4F, props()));

    public static final RegistryObject<Item> ADAMANTITE_PICKAXE = ITEMS.register("adamantite_pickaxe",
            () -> new PickaxeItem(AdamantiteTier.INSTANCE, 1, -2.8F, props()));

    public static final RegistryObject<Item> ADAMANTITE_AXE = ITEMS.register("adamantite_axe",
            () -> new AxeItem(AdamantiteTier.INSTANCE, 5.0F, -3.0F, props()));

    public static final RegistryObject<Item> ADAMANTITE_SHOVEL = ITEMS.register("adamantite_shovel",
            () -> new ShovelItem(AdamantiteTier.INSTANCE, 1.5F, -3.0F, props()));

    public static final RegistryObject<Item> ADAMANTITE_HOE = ITEMS.register("adamantite_hoe",
            () -> new HoeItem(AdamantiteTier.INSTANCE, -5, 0.0F, props()));

    // ---------- Броня ----------
    public static final RegistryObject<Item> ADAMANTITE_HELMET = ITEMS.register("adamantite_helmet",
            () -> new ArmorItem(AdamantiteArmorMaterial.INSTANCE, EquipmentSlotType.HEAD, props()));

    public static final RegistryObject<Item> ADAMANTITE_CHESTPLATE = ITEMS.register("adamantite_chestplate",
            () -> new ArmorItem(AdamantiteArmorMaterial.INSTANCE, EquipmentSlotType.CHEST, props()));

    public static final RegistryObject<Item> ADAMANTITE_LEGGINGS = ITEMS.register("adamantite_leggings",
            () -> new ArmorItem(AdamantiteArmorMaterial.INSTANCE, EquipmentSlotType.LEGS, props()));

    public static final RegistryObject<Item> ADAMANTITE_BOOTS = ITEMS.register("adamantite_boots",
            () -> new ArmorItem(AdamantiteArmorMaterial.INSTANCE, EquipmentSlotType.FEET, props()));

    // ---------- Предметы-блоки (чтобы блоки можно было держать в руке и ставить) ----------
    public static final RegistryObject<Item> ADAMANTITE_ORE = ITEMS.register("adamantite_ore",
            () -> new BlockItem(ModBlocks.ADAMANTITE_ORE.get(), props()));

    public static final RegistryObject<Item> POWER_DYNAMITE = ITEMS.register("power_dynamite",
            () -> new BlockItem(ModBlocks.POWER_DYNAMITE.get(), props()));

    public static final RegistryObject<Item> FIRE_DYNAMITE = ITEMS.register("fire_dynamite",
            () -> new BlockItem(ModBlocks.FIRE_DYNAMITE.get(), props()));
}
