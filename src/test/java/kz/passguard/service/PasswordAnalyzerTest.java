package kz.passguard.service;
import kz.passguard.model.PasswordStrength;import kz.passguard.repository.CommonPasswordRepository;import kz.passguard.validator.PasswordValidator;import org.junit.jupiter.api.Test;import java.io.ByteArrayInputStream;import java.nio.charset.StandardCharsets;import java.util.List;import static org.junit.jupiter.api.Assertions.*;
class PasswordAnalyzerTest {
 private final PasswordAnalyzer analyzer=new PasswordAnalyzer();
 @Test void emptyPasswordIsWeak(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("").strength());}
 @Test void shortPasswordIsWeak(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("aB1!").strength());}
 @Test void lowercaseDetected(){assertTrue(analyzer.analyze("abcdefgh").lowercase());}
 @Test void uppercaseDetected(){assertTrue(analyzer.analyze("ABCDEFGH").uppercase());}
 @Test void digitsDetected(){assertTrue(analyzer.analyze("12345678").numbers());}
 @Test void specialsDetected(){assertTrue(analyzer.analyze("!@#$%^&*").specialCharacters());}
 @Test void mixedPasswordDetected(){var r=analyzer.analyze("Abc123!xyz");assertTrue(r.lowercase()&&r.uppercase()&&r.numbers()&&r.specialCharacters());}
 @Test void commonPasswordWeak(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("password").strength());}
 @Test void numericSequenceIsWeak(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("12345678").strength());}
 @Test void repeatedRunDetected(){assertTrue(analyzer.analyze("Abc111!xyZ").repeatedCharacters());}
 @Test void entropyUsesPoolAndLength(){assertEquals(8*Math.log(26)/Math.log(2),new EntropyCalculator().calculate("abcdefgh"),1e-9);}
 @Test void weakClassification(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("abc").strength());}
 @Test void mediumClassification(){assertEquals(PasswordStrength.MEDIUM,analyzer.analyze("AxYzKLM789").strength());}
 @Test void strongClassification(){assertEquals(PasswordStrength.STRONG,analyzer.analyze("Aq7!mZ2#vP9@xR").strength());}
 @Test void veryStrongClassification(){assertEquals(PasswordStrength.VERY_STRONG,analyzer.analyze("Q7!mZ2@vP9#xR4$kL6^").strength());}
 @Test void recommendationsReflectMissingRules(){var r=analyzer.analyze("abcdef");assertTrue(r.recommendations().stream().anyMatch(x->x.contains("12")));assertTrue(r.recommendations().stream().anyMatch(x->x.contains("Сандар")));}
 @Test void unusualSymbolsDoNotCrash(){assertTrue(analyzer.analyze("ab😀!ABC123xy").length()>=12);}
 @Test void whitespaceCountsInLength(){assertEquals(9,analyzer.analyze("Abc 123!x").length());}
 @Test void unicodeCodePointsCountAsOne(){assertEquals(1,analyzer.analyze("😀").length());}
 @Test void missingResourceIsGraceful(){var repo=new CommonPasswordRepository(null);assertFalse(repo.isAvailable());assertFalse(repo.isCommon("password"));}
 @Test void longPasswordRejected(){assertThrows(IllegalArgumentException.class,()->analyzer.analyze("a".repeat(1025)));}
 @Test void oneCharacterIsWeak(){assertEquals(PasswordStrength.WEAK,analyzer.analyze("x").strength());}
 @Test void commonAndRepeatedAreBothReported(){var r=analyzer.analyze("123456");assertTrue(r.commonPassword());assertTrue(r.simpleSequence());}
 @Test void dictionaryIsCaseInsensitive(){assertTrue(analyzer.analyze("PASSWORD").commonPassword());}
 @Test void invalidMenuChoiceIsRejected(){assertEquals(-1,kz.passguard.util.InputValidator.menuChoice("oops"));}
 @Test void nullPasswordRejected(){assertThrows(IllegalArgumentException.class,()->analyzer.analyze(null));}
 @Test void commonPasswordListContainsAtLeastThirtyEntries(){assertTrue(new CommonPasswordRepository().size()>=30);}
 @Test void noRecommendationForFullyCompliantPasswordExceptPrivacyReminder(){var r=analyzer.analyze("Q7!mZ2@vP9#xR4$k");assertTrue(r.recommendations().contains("Парольді ешкіммен бөліспе."));}
 @Test void sequencePatternFindsKeyboardSequence(){assertTrue(new PasswordValidator().hasSimpleSequence("Qwerty!987"));}
}
