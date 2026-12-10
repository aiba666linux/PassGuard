package kz.passguard.validator;
import java.util.regex.Pattern;
public class PasswordValidator {
 public boolean hasLower(String s){return hit(PasswordPatterns.LOWER,s);} public boolean hasUpper(String s){return hit(PasswordPatterns.UPPER,s);} public boolean hasDigit(String s){return hit(PasswordPatterns.DIGIT,s);} public boolean hasSpecial(String s){return hit(PasswordPatterns.SPECIAL,s);}
 public boolean hasRepeatedRun(String s){return hit(PasswordPatterns.REPEATED,s);} public boolean hasSimpleSequence(String s){return hit(PasswordPatterns.SEQUENCE,s);}
 private boolean hit(Pattern p,String s){return s!=null&&p.matcher(s).find();}
}
