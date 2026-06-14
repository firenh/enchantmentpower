package firenh.enchantmentpower;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import firenh.enchantmentpower.registry.EEEnchantmentTags;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;


public class EleanorsEnchantments implements ModInitializer {
	public static final String MODID = "eleanorsenchantments";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

	@Override
	public void onInitialize() {
		new EEEnchantmentTags();
		// ItemChecks.init();
	}

	public static Identifier id(String id) {
		if (Objects.isNull(id)) return null;
		return Identifier.fromNamespaceAndPath(MODID, id);
	}

	public static Identifier vid(String id) {
		if (Objects.isNull(id)) return null;
		return Identifier.fromNamespaceAndPath("minecraft", id);
	}

	public static void log(String info) {
		LOGGER.info(info);
	}
}