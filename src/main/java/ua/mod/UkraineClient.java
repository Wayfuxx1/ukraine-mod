package ua.mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

public class UkraineClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(UkraineMod.TRYZUB, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(UkraineMod.RUSHNYK, RenderLayer.getCutout());
    }
}
