package ua.mod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class UkraineMod implements ModInitializer {
    private static final List<Item> ALL = new ArrayList<>();

    public static final Item VYSHYVANKA_POLTAVA = item("vyshyvanka_poltava", new ArmorItem(new ClothMaterial("ukraine_vyshyvanka_poltava"), ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item VYSHYVANKA_KYIV = item("vyshyvanka_kyiv", new ArmorItem(new ClothMaterial("ukraine_vyshyvanka_kyiv"), ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item VYSHYVANKA_BORSHCHIV = item("vyshyvanka_borshchiv", new ArmorItem(new ClothMaterial("ukraine_vyshyvanka_borshchiv"), ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item VYSHYVANKA_HUTSUL = item("vyshyvanka_hutsul", new ArmorItem(new ClothMaterial("ukraine_vyshyvanka_hutsul"), ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item VYSHYVANKA_NATIONAL = item("vyshyvanka_national", new ArmorItem(new ClothMaterial("ukraine_vyshyvanka_national"), ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item VINOK = item("vinok", new ArmorItem(new ClothMaterial("ukraine_vinok"), ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item SHAROVARY = item("sharovary", new ArmorItem(new ClothMaterial("ukraine_sharovary"), ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item CHOBOTY = item("choboty", new ArmorItem(new ClothMaterial("ukraine_choboty"), ArmorItem.Type.BOOTS, new Item.Settings()));
    public static final Item SHABLIA = item("shablia", new SwordItem(ToolMaterials.IRON, 4, -2.3f, new Item.Settings()));
    public static final Item SHASHKA = item("shashka", new SwordItem(ToolMaterials.IRON, 2, -1.8f, new Item.Settings()));
    public static final Item BULAVA = item("bulava", new SwordItem(ToolMaterials.IRON, 6, -3.1f, new Item.Settings()));
    public static final Item SALO = item("salo", food(5, 0.8f));
    public static final Item VARENYKY = item("varenyky", food(6, 0.7f));
    public static final Item BORSHCH = item("borshch", new StewItem(new Item.Settings().maxCount(1).food(new FoodComponent.Builder().hunger(12).saturationModifier(0.9f).build())));

    public static final Block FLAG_UKRAINE = block("flag_ukraine", true);
    public static final Block FLAG_COSSACK = block("flag_cossack", true);
    public static final Block TRYZUB = block("tryzub", false);
    public static final Block RUSHNYK = block("rushnyk", false);

    private static Identifier id(String name) { return new Identifier("ukraine", name); }

    private static Item item(String name, Item item) {
        ALL.add(item);
        return Registry.register(Registries.ITEM, id(name), item);
    }

    private static Item food(int hunger, float saturation) {
        return new Item(new Item.Settings().food(
                new FoodComponent.Builder().hunger(hunger).saturationModifier(saturation).build()));
    }

    private static Block block(String name, boolean flag) {
        Block block = Registry.register(Registries.BLOCK, id(name), new WallDecorBlock(
                AbstractBlock.Settings.create().strength(1.0f).sounds(BlockSoundGroup.WOOD).nonOpaque(), flag));
        item(name, new BlockItem(block, new Item.Settings()));
        return block;
    }

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM_GROUP, id("main"), FabricItemGroup.builder()
                .icon(() -> new ItemStack(VYSHYVANKA_KYIV))
                .displayName(Text.translatable("itemGroup.ukraine"))
                .entries((context, entries) -> ALL.forEach(entries::add))
                .build());

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTicks() % 40 != 0) return;
            server.getPlayerManager().getPlayerList().forEach(UkraineMod::applyBonuses);
        });
    }

    private static void applyBonuses(ServerPlayerEntity player) {
        Item chest = player.getEquippedStack(EquipmentSlot.CHEST).getItem();
        if (chest == VYSHYVANKA_POLTAVA) effect(player, StatusEffects.LUCK);
        if (chest == VYSHYVANKA_KYIV) effect(player, StatusEffects.SPEED);
        if (chest == VYSHYVANKA_BORSHCHIV) effect(player, StatusEffects.RESISTANCE);
        if (chest == VYSHYVANKA_HUTSUL) effect(player, StatusEffects.JUMP_BOOST);
        if (chest == VYSHYVANKA_NATIONAL) effect(player, StatusEffects.HERO_OF_THE_VILLAGE);

        // Повний козацький стрій: будь-яка вишиванка, шаровари та чоботи
        boolean shirt = chest == VYSHYVANKA_POLTAVA || chest == VYSHYVANKA_KYIV || chest == VYSHYVANKA_BORSHCHIV
                || chest == VYSHYVANKA_HUTSUL || chest == VYSHYVANKA_NATIONAL;
        if (shirt && player.getEquippedStack(EquipmentSlot.LEGS).getItem() == SHAROVARY
                && player.getEquippedStack(EquipmentSlot.FEET).getItem() == CHOBOTY) {
            effect(player, StatusEffects.STRENGTH);
        }
    }

    private static void effect(ServerPlayerEntity player, StatusEffect effect) {
        player.addStatusEffect(new StatusEffectInstance(effect, 100, 0, true, false, true));
    }
}
