package dev.lumyrix.pinglessai.tracker;

import dev.lumyrix.pinglessai.config.PinglessConfig;
public final class AttackCooldownTracker {

    private static float displayed     = 1.0f;
    private static float prevDisplayed = 1.0f;

    private AttackCooldownTracker() {}

    /** Smooths sudden downward server corrections while following normal cooldown fill. */
    public static float observeVanilla(float vanilla, float partialTick) {
        if (!PinglessConfig.isEnabled()) return vanilla;
        prevDisplayed = displayed;
        if (vanilla < displayed - 0.05f) {
            displayed = Math.max(vanilla, displayed - 0.07f);
        } else {
            displayed = vanilla;
        }
        return getInterpolated(partialTick);
    }

    /** Chamado quando o jogador ataca (client-side). */
    public static void onAttack() {
        if (PinglessConfig.isEnabled()) {
            displayed     = 0.0f;
            prevDisplayed = 0.0f;
        }
    }

    /** Valor interpolado com partial tick — igual ao vanilla getAttackStrengthScale(pt). */
    public static float getInterpolated(float partialTick) {
        return prevDisplayed + (displayed - prevDisplayed) * partialTick;
    }

    public static float getDisplayed() { return displayed; }

    public static boolean isActive() { return PinglessConfig.isEnabled(); }
}
