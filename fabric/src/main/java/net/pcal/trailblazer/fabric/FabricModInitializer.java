package net.pcal.trailblazer.fabric;

import net.fabricmc.api.ModInitializer;
import net.pcal.trailblazer.TrailblazerInitializer;

public final class FabricModInitializer implements ModInitializer {

    @Override
    public void onInitialize() {
        TrailblazerInitializer.initialize();
    }
}
