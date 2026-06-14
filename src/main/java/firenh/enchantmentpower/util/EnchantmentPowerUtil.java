package firenh.enchantmentpower.util;

import firenh.enchantmentpower.EleanorsEnchantments;
import firenh.enchantmentpower.registry.EEEnchantmentTags;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class EnchantmentPowerUtil {
    public static final int LEVELS_FOR_MAX_ENCHANTMENT = 20;
    public static final int MAX_LEVELS = 64;

    public static int getEnchantmentLevels(ItemStack itemStack) {
        if (itemStack.is(Items.ENCHANTED_BOOK)) {
            // EleanorsEnchantments.LOGGER.info("is enchanted book!");
            return getEnchantmentLevels(itemStack.get(DataComponents.STORED_ENCHANTMENTS));
        }

        if (!itemStack.isEnchanted()) return -1;
        return getEnchantmentLevels(EnchantmentHelper.getEnchantmentsForCrafting(itemStack));
    }

    public static int getEnchantmentLevels(ItemEnchantments component) {
        int power = 0;

        for (Entry<Holder<Enchantment>> entry : component.entrySet()) {
            power += EnchantmentPowerUtil.getEnchantmentLevels(entry.getKey(), entry.getIntValue());
        }

        return power;
    }

    @SuppressWarnings("null")
    public static int getEnchantmentLevels(Holder<Enchantment> enchantment, int level) {
        int x = -(level - enchantment.value().getMaxLevel());
        int levels = (int) Math.ceil((double) LEVELS_FOR_MAX_ENCHANTMENT * Math.pow(2, -x));
        if (enchantment.is(EEEnchantmentTags.MAX_LEVELS_050)) levels = (int) Math.ceil(0.50 * levels);
        if (enchantment.is(EEEnchantmentTags.MAX_LEVELS_075)) levels = (int) Math.ceil(0.75 * levels);
        if (enchantment.is(EEEnchantmentTags.MAX_LEVELS_125)) levels = (int) Math.floor(1.25 * levels);
        if (enchantment.is(EEEnchantmentTags.MAX_LEVELS_150)) levels = (int) Math.floor(1.50 * levels);
        if (enchantment.is(EleanorsEnchantments.vid("mending"))) levels = (int) Math.floor(1.50 * levels);
        if (enchantment.is(EnchantmentTags.CURSE)) levels = -1 * levels;
        return levels;
    }

    public static int getMaxLevels() {
        return MAX_LEVELS;
    }
} 