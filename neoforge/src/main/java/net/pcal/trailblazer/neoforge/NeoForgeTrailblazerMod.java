package net.pcal.trailblazer.neoforge;

import net.neoforged.fml.IExtensionPoint.DisplayTest;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.pcal.trailblazer.TrailblazerInitializer;

@Mod("trailblazer")
public final class NeoForgeTrailblazerMod {

    public NeoForgeTrailblazerMod() {
        ModLoadingContext.get().registerExtensionPoint(DisplayTest.class,
                () -> new DisplayTest(() -> DisplayTest.IGNORESERVERONLY, (version, fromServer) -> true));
        TrailblazerInitializer.initialize();
    }
}
