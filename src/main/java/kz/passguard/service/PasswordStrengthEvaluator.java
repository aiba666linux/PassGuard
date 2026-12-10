package kz.passguard.service;
import kz.passguard.model.PasswordStrength;

public class PasswordStrengthEvaluator {
    public static final int MIN_RECOMMENDED_LENGTH = 12;
    public static final double MEDIUM_ENTROPY = 35;
    public static final double STRONG_ENTROPY = 60;
    public static final double VERY_STRONG_ENTROPY = 80;

    /**
     * Project heuristic: short/common/patterned passwords are WEAK; otherwise
     * length below 12 or entropy below 35 bits is MEDIUM; the remaining scores
     * are STRONG, except 16+ characters and 80+ bits are VERY_STRONG.
     */
    public PasswordStrength evaluate(int length, double entropy, boolean common, boolean repeated, boolean sequence) {
        if (length < 8 || common || sequence || repeated) return PasswordStrength.WEAK;
        if (length < MIN_RECOMMENDED_LENGTH || entropy < MEDIUM_ENTROPY) return PasswordStrength.MEDIUM;
        if (entropy < STRONG_ENTROPY) return PasswordStrength.STRONG;
        if (entropy >= VERY_STRONG_ENTROPY && length >= 16) return PasswordStrength.VERY_STRONG;
        return PasswordStrength.STRONG;
    }
}
