package firenh.enchantmentpower.registry;

import firenh.enchantmentpower.EleanorsEnchantments;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class EEEnchantmentTags {
    public static final TagKey<Enchantment> EXCLUSIVE = of("exclusive");
    public static final TagKey<Enchantment> MAX_LEVELS_050 = of("max_levels_050");
    public static final TagKey<Enchantment> MAX_LEVELS_075 = of("max_levels_075");
    public static final TagKey<Enchantment> MAX_LEVELS_125 = of("max_levels_125");
    public static final TagKey<Enchantment> MAX_LEVELS_150 = of("max_levels_150");
    public static final TagKey<Enchantment> DESTROYS_COBWEBS = of("destroys_cobwebs");

    @SuppressWarnings("null")
    private static TagKey<Enchantment> of(String id) {
        return TagKey.create(Registries.ENCHANTMENT, EleanorsEnchantments.id(id));
    }
}
