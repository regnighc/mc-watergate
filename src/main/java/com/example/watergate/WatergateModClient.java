package com.example.watergate;

import com.example.watergate.registry.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

@Environment(EnvType.CLIENT)
public class WatergateModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Register cutout render layer so the vanilla glass texture renders transparently.
        // Without this the block renders as a solid black cube.
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.WATERGATE_BLOCK, RenderLayer.getCutout());
    }
}
