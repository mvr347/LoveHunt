package me.lovelace.loveHunt.service;

/** Pure decisions for what the admin bypass (LoveEssential /lea bypass) lifts in bounty creation. */
public final class BypassRules {
    private BypassRules() {
    }

    /** The per-creator active bounty limit; bypass lifts it. */
    public static boolean creatorLimitReached(int active, int max, boolean bypass) {
        return !bypass && active >= max;
    }

    /** Remaining same-target cooldown; bypass lifts it. */
    public static long sameTargetCooldownLeft(long left, boolean bypass) {
        return bypass ? 0L : Math.max(0L, left);
    }

    /** The anti-spam command throttle; bypass lifts it. */
    public static boolean commandThrottled(long now, long last, long cooldownMs, boolean bypass) {
        return !bypass && now - last < cooldownMs;
    }
}
