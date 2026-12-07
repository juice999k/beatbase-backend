package cl.beatbase.service;
import cl.beatbase.web.ApiException;import cl.beatbase.web.Requests;import cl.beatbase.model.Address;
public class Rules {
 public static void require(boolean test,int status,String message){if(!test)throw new ApiException(status,message);}
 public static String email(String email){String x=email.trim().toLowerCase(java.util.Locale.ROOT);require(x.matches("^[^\\s@]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$"),400,"Usa correo @duoc.cl, @profesor.duoc.cl o @gmail.com.");return x;}
 public static String run(String run){String s=run.trim().toUpperCase();require(s.matches("[0-9]{6,8}[0-9K]"),400,"RUN sin puntos ni guion, entre 7 y 9 caracteres.");int total=0,m=2;for(int i=s.length()-2;i>=0;i--){total+=(s.charAt(i)-'0')*m;m=m==7?2:m+1;}int v=11-total%11;char expected=v==11?'0':v==10?'K':(char)('0'+v);require(expected==s.charAt(s.length()-1),400,"El dígito verificador del RUN es incorrecto.");return s;}
 public static Address address(Requests.AddressInput x){Address a=new Address();a.calle=x.calle().trim();a.depto=x.depto()==null?"":x.depto().trim();a.region=x.region();a.comuna=x.comuna();return a;}
}
