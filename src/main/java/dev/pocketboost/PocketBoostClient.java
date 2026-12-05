package dev.pocketboost;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public final class PocketBoostClient implements ClientModInitializer {
    public static final String MOD_ID = "pocketboost";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private final AdaptiveOptimizer optimizer = new AdaptiveOptimizer();
    @Override public void onInitializeClient() {
        LOGGER.info("PocketBoost initialized.");
        ClientTickEvents.END_CLIENT_TICK.register(optimizer::tick);
    }
}
