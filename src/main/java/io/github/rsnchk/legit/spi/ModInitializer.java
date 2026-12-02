package io.github.rsnchk.legit.spi;

/**
 * Entry point of a mod.
 * <p>
 * Legit Loader calls {@link #onInitialize()} once when it loads the mod.
 * That call starts the mod.
 */
@FunctionalInterface
public interface ModInitializer {

    /**
     * Starts the mod.
     * <p>
     * Legit Loader calls this method once when it loads the mod.
     * Put the code that starts the mod here.
     */
    void onInitialize();

}
