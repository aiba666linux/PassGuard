package kz.passguard.model;
import java.util.*;
public record PasswordAnalysisResult(int length, boolean lowercase, boolean uppercase, boolean numbers, boolean specialCharacters, boolean commonPassword, boolean repeatedCharacters, boolean simpleSequence, double entropyBits, PasswordStrength strength, List<String> recommendations) { public PasswordAnalysisResult { recommendations=List.copyOf(recommendations); } }
