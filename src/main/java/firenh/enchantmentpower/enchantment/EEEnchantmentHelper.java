package firenh.enchantmentpower.enchantment;

import org.apache.commons.lang3.mutable.MutableFloat;

import firenh.enchantmentpower.EleanorsEnchantments;
import firenh.enchantmentpower.registry.EEEnchantmentTags;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

public class EEEnchantmentHelper {
    public static boolean hasUnravelling(ItemStack stack, LivingEntity user) {
        for (Entry<Holder<Enchantment>> entry : stack.getEnchantments().entrySet()) {
            if (entry.getKey().is(EEEnchantmentTags.DESTROYS_COBWEBS)) {
                return true;
            };
        }
 
        return false;
	}
}
