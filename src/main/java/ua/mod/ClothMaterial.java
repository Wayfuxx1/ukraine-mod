package ua.mod;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public record ClothMaterial(String name) implements ArmorMaterial {
    @Override public int getDurability(ArmorItem.Type type) { return 160; }
    @Override public int getProtection(ArmorItem.Type type) {
        return switch (type) { case CHESTPLATE -> 4; case LEGGINGS -> 3; default -> 2; };
    }
    @Override public int getEnchantability() { return 20; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ITEM_ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.ofItems(Items.LEATHER); }
    @Override public String getName() { return name; }
    @Override public float getToughness() { return 0; }
    @Override public float getKnockbackResistance() { return 0; }
}
