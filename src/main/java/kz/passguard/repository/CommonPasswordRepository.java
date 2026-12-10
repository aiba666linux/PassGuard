package kz.passguard.repository;
import java.io.*; import java.nio.charset.StandardCharsets; import java.util.*;
public class CommonPasswordRepository {
 private final Set<String> passwords;
 public CommonPasswordRepository(){this(CommonPasswordRepository.class.getResourceAsStream("/common-passwords.txt"));}
 public CommonPasswordRepository(InputStream input){Set<String> values=new HashSet<>(); if(input!=null)try(var r=new BufferedReader(new InputStreamReader(input,StandardCharsets.UTF_8))){String line;while((line=r.readLine())!=null)if(!line.isBlank()&&!line.startsWith("#"))values.add(line.trim().toLowerCase(Locale.ROOT));}catch(IOException ignored){} passwords=Set.copyOf(values);}
 public boolean isCommon(String password){return password!=null&&passwords.contains(password.toLowerCase(Locale.ROOT));} public boolean isAvailable(){return !passwords.isEmpty();} public int size(){return passwords.size();}
}
