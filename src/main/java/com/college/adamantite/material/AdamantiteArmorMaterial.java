package com.college.adamantite.material;

import com.college.adamantite.init.ModItems;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.IArmorMaterial;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;

// Материал брони. Все значения чуть выше, чем у незерита.
public class AdamantiteArmorMaterial implements IArmorMaterial {

    public static final AdamantiteArmorMaterial INSTANCE = new AdamantiteArmorMaterial();

    // Порядок в массивах: ботинки, поножи, нагрудник, шлем
    private static final int[] BASE_DURABILITY = {13, 15, 16, 11};
    private static final int[] PROTECTION = {4, 7, 9, 4}; // незерит: 3, 6, 8, 3

    @Override
    public int getDurability(EquipmentSlotType slot) {
        return BASE_DURABILITY[slot.getIndex()] * 45; // незерит умножает на 37
    }

    @Override
    public int getDamageReductionAmount(EquipmentSlotType slot) {
        return PROTECTION[slot.getIndex()];
    }

    @Override
    public int getEnchantability() {
        return 18;
    }

    @Override
    public SoundEvent getSoundEvent() {
        return SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE; // звук надевания
    }

    @Override
    public Ingredient getRepairMaterial() {
        return Ingredient.fromItems(ModItems.ADAMANTITE_INGOT.get());
    }

    @Override
    public String getName() {
        // По этому имени игра ищет текстуру брони на игроке:
        // assets/adamantite/textures/models/armor/adamantite_layer_1.png и _layer_2.png
        return "adamantite:adamantite";
    }

    @Override
    public float getToughness() {
        return 4.0F;   // твёрдость брони (незерит - 3)
    }

    @Override
    public float getKnockbackResistance() {
        return 0.15F;  // сопротивление отбрасыванию (незерит - 0.1)
    }
}
