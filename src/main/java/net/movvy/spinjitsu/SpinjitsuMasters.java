package net.movvy.spinjitsu;

import net.fabricmc.api.ModInitializer;
import net.movvy.spinjitsu.item.ModItemGroups;
import net.movvy.spinjitsu.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpinjitsuMasters implements ModInitializer {
	public static final String MOD_ID = "spinjitsu-masters";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModItemGroups.registerModGroups();

		LOGGER.info("Hello Future Spinjitsu Users");
	}
}
