package kz.passguard.service;
import kz.passguard.model.PasswordAnalysisResult; import java.util.*;
public class RecommendationService {
 public List<String> recommendations(int length,boolean lower,boolean upper,boolean digit,boolean special,boolean common,boolean repeated,boolean sequence){List<String> r=new ArrayList<>();if(length<12)r.add("Парольді кемінде 12 символға дейін ұзарт.");if(!lower||!upper)r.add("Үлкен және кіші әріптерді араластыр.");if(!digit)r.add("Сандарды қос.");if(!special)r.add("Арнайы символдарды пайдалан.");if(common)r.add("Жиі қолданылатын парольдерді қолданба.");if(repeated)r.add("Бірдей символдарды қатарынан қайталама.");if(sequence)r.add("Қарапайым тізбектерден аулақ бол.");if(r.isEmpty())r.add("Парольді ешкіммен бөліспе.");return List.copyOf(r);}
 public List<String> recommendations(PasswordAnalysisResult a){return a.recommendations();}
}
