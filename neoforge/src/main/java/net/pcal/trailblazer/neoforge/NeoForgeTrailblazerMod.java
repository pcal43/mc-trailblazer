package net.pcal.trailblazer.neoforge;

import net.neoforged.fml.common.Mod;
import net.pcal.trailblazer.TrailblazerInitializer;

@Mod("trailblazer")
public final class NeoForgeTrailblazerMod {

    public NeoForgeTrailblazerMod() {
        TrailblazerInitializer.initialize();
    }
}
