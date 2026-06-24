package com.example.watergate;

import com.example.watergate.registry.ModBlocks;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WatergateMod implements ModInitializer {

    public static final String MOD_ID = "watergate";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        LOGGER.info("Watergate mod initialized");
    }
}
