package kz.passguard.service;
import kz.passguard.validator.PasswordValidator;
public class EntropyCalculator {
 private final PasswordValidator validator; public EntropyCalculator(){this(new PasswordValidator());} public EntropyCalculator(PasswordValidator v){validator=v;}
 public double calculate(String password){if(password==null||password.isEmpty())return 0;int pool=0;if(validator.hasLower(password))pool+=26;if(validator.hasUpper(password))pool+=26;if(validator.hasDigit(password))pool+=10;if(validator.hasSpecial(password))pool+=32; if(password.chars().anyMatch(Character::isWhitespace))pool+=1;return pool==0?0:password.codePointCount(0,password.length())*(Math.log(pool)/Math.log(2));}
}
