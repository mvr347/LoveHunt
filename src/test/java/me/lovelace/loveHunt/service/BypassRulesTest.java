package me.lovelace.loveHunt.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BypassRulesTest {
    @Test
    void creatorLimitOnlyHoldsWithoutBypass() {
        assertTrue(BypassRules.creatorLimitReached(3, 3, false));
        assertFalse(BypassRules.creatorLimitReached(2, 3, false));
        assertFalse(BypassRules.creatorLimitReached(9, 3, true));
    }

    @Test
    void sameTargetCooldownIsLiftedByBypass() {
        assertEquals(5000L, BypassRules.sameTargetCooldownLeft(5000L, false));
        assertEquals(0L, BypassRules.sameTargetCooldownLeft(5000L, true));
    }

    @Test
    void commandThrottleIsLiftedByBypass() {
        assertTrue(BypassRules.commandThrottled(1000, 900, 700, false));
        assertFalse(BypassRules.commandThrottled(1000, 900, 700, true));
        assertFalse(BypassRules.commandThrottled(2000, 900, 700, false));
    }
}
