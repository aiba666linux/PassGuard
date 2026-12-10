package kz.passguard.service;
import kz.passguard.model.*;import kz.passguard.repository.CommonPasswordRepository;import kz.passguard.validator.PasswordValidator;
public class PasswordAnalyzer {
 private final PasswordValidator validator;private final EntropyCalculator entropy;private final PasswordStrengthEvaluator evaluator;private final RecommendationService recommendations;private final CommonPasswordRepository common;
 public PasswordAnalyzer(){this(new PasswordValidator(),new EntropyCalculator(),new PasswordStrengthEvaluator(),new RecommendationService(),new CommonPasswordRepository());}
 public PasswordAnalyzer(PasswordValidator v,EntropyCalculator e,PasswordStrengthEvaluator s,RecommendationService r,CommonPasswordRepository c){validator=v;entropy=e;evaluator=s;recommendations=r;common=c;}
 public PasswordAnalysisResult analyze(String p){if(p==null)throw new IllegalArgumentException("Пароль null болмауы керек.");if(p.codePointCount(0,p.length())>1024)throw new IllegalArgumentException("Пароль ең көбі 1024 символ болуы керек.");boolean l=validator.hasLower(p),u=validator.hasUpper(p),d=validator.hasDigit(p),sp=validator.hasSpecial(p),co=common.isCommon(p),re=validator.hasRepeatedRun(p),sq=validator.hasSimpleSequence(p);double h=entropy.calculate(p);PasswordStrength level=evaluator.evaluate(p.codePointCount(0,p.length()),h,co,re,sq);return new PasswordAnalysisResult(p.codePointCount(0,p.length()),l,u,d,sp,co,re,sq,h,level,recommendations.recommendations(p.codePointCount(0,p.length()),l,u,d,sp,co,re,sq));}
 public boolean commonListAvailable(){return common.isAvailable();}
}
