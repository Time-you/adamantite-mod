package com.college.adamantite.material;

import com.college.adamantite.init.ModItems;
import net.minecraft.item.IItemTier;
import net.minecraft.item.crafting.Ingredient;

// Материал инструментов. Все значения чуть выше, чем у незерита.
public class AdamantiteTier implements IItemTier {

    public static final AdamantiteTier INSTANCE = new AdamantiteTier();

    @Override
    public int getMaxUses() {
        return 2500;   // прочность (незерит - 2031)
    }

    @Override
    public float getEfficiency() {
        return 10.0F;  // скорость добычи (незерит - 9)
    }

    @Override
    public float getAttackDamage() {
        return 5.0F;   // бонус к урону (незерит - 4)
    }

    @Override
    public int getHarvestLevel() {
        return 5;      // уровень добычи (незерит - 4)
    }

    @Override
    public int getEnchantability() {
        return 18;     // зачаровываемость (незерит - 15)
    }

    @Override
    public Ingredient getRepairMaterial() {
        return Ingredient.fromItems(ModItems.ADAMANTITE_INGOT.get()); // чинится слитком на наковальне
    }
}
