package network.vonix.bod.dimdoorsdeathguard;

import net.neoforged.fml.common.Mod;

/** Server-side companion patch for DimensionalDoors' death-to-Limbo path. */
@Mod(DimDoorsDeathGuard.MODID)
public final class DimDoorsDeathGuard {
    public static final String MODID = "vonixdimdoorsdeathguard";

    public DimDoorsDeathGuard() {
        // The patch is installed by the declared server mixin below.
    }
}