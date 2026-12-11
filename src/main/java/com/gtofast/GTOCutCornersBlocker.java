package com.gtofast;

import net.minecraftforge.fml.ModList;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Prevents GTOCutCorners from applying its independent one-tick patch set.
 *
 * GTOCutCorners keeps its patch lifecycle in private static state and starts
 * the native JVMTI patch from its ServerStartingEvent handler. GTOFast is
 * ordered before that optional mod and closes both the startup and login
 * fallback gates before either handler can run.
 */
final class GTOCutCornersBlocker {

    private static final String MOD_ID = "gtocutcorners";
    private static final String ENTRYPOINT = "com.gtocutcorners.GTOCutCorners";

    private GTOCutCornersBlocker() {}

    static boolean isPresent() {
        return ModList.get().isLoaded(MOD_ID);
    }

    static boolean disablePatching() {
        if (!isPresent()) {
            return false;
        }

        try {
            Class<?> entrypoint = Class.forName(ENTRYPOINT, false, GTOFast.class.getClassLoader());

            setAtomicBoolean(entrypoint, "patchStarted", true);
            setAtomicBoolean(entrypoint, "patchDone", true);

            Object config = getStaticField(entrypoint, "config");
            if (config != null) {
                setBooleanField(config, "oneTickMode", false);
                setBooleanField(config, "patchVanilla", false);
                setBooleanField(config, "patchGT", false);
                setBooleanField(config, "patchGTMass", false);
            }

            GTOFast.LOGGER.info("[GTOFast] GTOCutCorners acceleration patching disabled");
            return true;
        } catch (Throwable t) {
            GTOFast.LOGGER.warn("[GTOFast] Could not disable GTOCutCorners patching: {}", t.toString());
            return false;
        }
    }

    private static Object getStaticField(Class<?> owner, String name) throws ReflectiveOperationException {
        Field field = owner.getDeclaredField(name);
        field.setAccessible(true);
        return field.get(null);
    }

    private static void setAtomicBoolean(Class<?> owner, String name, boolean value)
            throws ReflectiveOperationException {
        Object target = getStaticField(owner, name);
        if (!(target instanceof AtomicBoolean flag)) {
            throw new IllegalStateException(owner.getName() + "." + name + " is not AtomicBoolean");
        }
        flag.set(value);
    }

    private static void setBooleanField(Object target, String name, boolean value)
            throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.setBoolean(target, value);
    }
}
