package dev.pocketboost;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
final class AdaptiveOptimizer {
    private static final int SAMPLE_TICKS = 100;
    private static final double LOW_THRESHOLD = 35.0;
    private static final double RECOVERY_THRESHOLD = 48.0;
    private long lastSample = System.nanoTime();
    private int ticks;
    private boolean reduced;
    private Object original;
    void tick(Minecraft client) {
        if (client == null || client.player == null || client.level == null) return;
        if (++ticks < SAMPLE_TICKS) return;
        ticks = 0;
        long now = System.nanoTime();
        double seconds = (now - lastSample) / 1_000_000_000.0;
        lastSample = now;
        if (seconds <= 0) return;
        // This measures client tick responsiveness, not rendered FPS.
        double rate = SAMPLE_TICKS / seconds;
        if (rate < LOW_THRESHOLD && !reduced) setMinimal(client);
        else if (rate > RECOVERY_THRESHOLD && reduced) restore(client);
    }
    private void setMinimal(Minecraft client) {
        try {
            Object option = particleOption(client);
            if (option == null) return;
            Method get = method(option.getClass(), "get", 0);
            Method set = method(option.getClass(), "set", 1);
            if (get == null || set == null) return;
            Object current = get.invoke(option);
            Object minimal = enumValue(current == null ? null : current.getClass(), "MINIMAL");
            if (minimal == null) return;
            original = current;
            set.invoke(option, minimal);
            reduced = true;
            PocketBoostClient.LOGGER.info("Reduced particles after sustained low client responsiveness.");
        } catch (ReflectiveOperationException | RuntimeException ex) {
            PocketBoostClient.LOGGER.debug("Particle setting adjustment unavailable on this client.", ex);
        }
    }
    private void restore(Minecraft client) {
        try {
            Object option = particleOption(client);
            Method set = option == null ? null : method(option.getClass(), "set", 1);
            if (set != null && original != null) set.invoke(option, original);
        } catch (ReflectiveOperationException | RuntimeException ex) {
            PocketBoostClient.LOGGER.debug("Could not restore particle setting.", ex);
        } finally {
            original = null;
            reduced = false;
        }
    }
    private static Object particleOption(Minecraft client) throws ReflectiveOperationException {
        Method getter = method(client.options.getClass(), "particles", 0);
        return getter == null ? null : getter.invoke(client.options);
    }
    private static Method method(Class<?> type, String name, int count) {
        for (Method m : type.getMethods()) {
            if (m.getName().equals(name) && m.getParameterCount() == count) {
                m.setAccessible(true);
                return m;
            }
        }
        return null;
    }
    private static Object enumValue(Class<?> type, String name) {
        if (type == null || !type.isEnum()) return null;
        for (Object value : type.getEnumConstants()) if (name.equals(value.toString())) return value;
        return null;
    }
}
