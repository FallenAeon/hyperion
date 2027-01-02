package com.fallenaeon.hyperionfixes;

public final class PointBlankShotContext {
    public static final ThreadLocal<Integer> SHOT_DEPTH = ThreadLocal.withInitial(() -> 0);

    private PointBlankShotContext() {}

    public static void enter() {
        SHOT_DEPTH.set(SHOT_DEPTH.get() + 1);
    }

    public static void exit() {
        int next = SHOT_DEPTH.get() - 1;
        if (next <= 0) {
            SHOT_DEPTH.remove();
        } else {
            SHOT_DEPTH.set(next);
        }
    }

    public static boolean isInShot() {
        return SHOT_DEPTH.get() > 0;
    }
}
