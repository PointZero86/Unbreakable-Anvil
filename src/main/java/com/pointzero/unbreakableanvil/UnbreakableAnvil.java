package com.pointzero.unbreakableanvil;

import com.pointzero.unbreakableanvil.block.ModBlocks;
import com.pointzero.unbreakableanvil.item.ModItemGroups;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnbreakableAnvil implements ModInitializer {
	public static final String MOD_ID = "unbreakable-anvil";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.initialize();
		ModItemGroups.initialize();
		LOGGER.info("A New Anvil Appeared!");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
