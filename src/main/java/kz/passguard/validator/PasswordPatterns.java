package kz.passguard.validator;
import java.util.regex.Pattern;
public final class PasswordPatterns {
 private PasswordPatterns() {}
 public static final Pattern LOWER=Pattern.compile("[a-z]"), UPPER=Pattern.compile("[A-Z]"), DIGIT=Pattern.compile("\\d"), SPECIAL=Pattern.compile("[^a-zA-Z0-9\\s]"), REPEATED=Pattern.compile("(.)\\1{2,}"), SEQUENCE=Pattern.compile("(?i)(0123|1234|2345|3456|4567|5678|6789|abcd|bcde|cdef|qwer|wert|erty|asdf|sdfg|zxcv)");
}
