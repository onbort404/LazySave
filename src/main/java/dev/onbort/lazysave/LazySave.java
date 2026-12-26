package dev.onbort.lazysave;

import net.neoforged.fml.common.Mod;

/**
 * Main entry point for LazySave.
 *
 * <p>LazySave is an experimental project exploring reduced world-save storage
 * by regenerating chunks that have not changed since world generation.</p>
 */
@Mod(LazySave.MOD_ID)
public final class LazySave {
    public static final String MOD_ID = "lazysave";

    public LazySave() {
        // Mod initialization will be added as the chunk persistence design is implemented.
    }
}
