package cl.beatbase.security;
import cl.beatbase.repository.*;import cl.beatbase.model.*;import java.io.IOException;import java.time.Instant;import java.util.*;import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;import org.springframework.context.annotation.*;import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;import org.springframework.security.config.http.SessionCreationPolicy;import org.springframework.security.web.SecurityFilterChain;import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;import org.springframework.security.core.authority.SimpleGrantedAuthority;import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;import org.springframework.security.core.context.SecurityContextHolder;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.security.oauth2.jwt.*;import org.springframework.security.oauth2.jose.jws.MacAlgorithm;import org.springframework.web.filter.OncePerRequestFilter;import org.springframework.web.cors.*;import jakarta.servlet.*;import jakarta.servlet.http.*;
@Configuration @EnableMethodSecurity public class SecurityConfig {
 @Bean PasswordEncoder passwords(){return new BCryptPasswordEncoder();}
 @Bean SecretKeySpec key(@Value("${app.jwt-secret}")String secret){byte[] key=secret.isBlank()?new byte[32]:secret.getBytes(java.nio.charset.StandardCharsets.UTF_8);if(secret.isBlank())new java.security.SecureRandom().nextBytes(key);if(key.length<32)throw new IllegalArgumentException("JWT_SECRET requiere al menos 32 bytes.");return new SecretKeySpec(key,"HmacSHA256");}
 @Bean JwtDecoder decoder(SecretKeySpec key){NimbusJwtDecoder d=NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();d.setJwtValidator(JwtValidators.createDefaultWithIssuer("beatbase"));return d;}
 @Bean CorsConfigurationSource cors(@Value("${app.cors-origins}")String origins){CorsConfiguration c=new CorsConfiguration();c.setAllowedOrigins(Arrays.asList(origins.split(",")));c.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("Authorization","Content-Type"));UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;}
 @Bean SecurityFilterChain filter(HttpSecurity http,JwtDecoder decoder,UserRepository users,SessionRepository sessions)throws Exception{
  http.csrf(c->c.disable()).cors(c->{}).sessionManagement(c->c.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
  http.authorizeHttpRequests(a->a.requestMatchers("/api/v1/auth/login","/api/v1/auth/register","/api/v1/auth/refresh","/api/v1/health","/api/v1/contact","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**","/error").permitAll().requestMatchers(org.springframework.http.HttpMethod.GET,"/api/v1/products/**","/api/v1/categories/**").permitAll().anyRequest().authenticated());
  http.exceptionHandling(e->e.authenticationEntryPoint((r,s,x)->error(s,401,"Inicia sesión para continuar.")).accessDeniedHandler((r,s,x)->error(s,403,"No tienes permisos para esta operación.")));
  http.addFilterBefore(new OncePerRequestFilter(){@Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
   String auth=req.getHeader("Authorization");if(auth!=null&&auth.startsWith("Bearer "))try{
    Jwt jwt=decoder.decode(auth.substring(7));UserAccount u=users.findById(jwt.getSubject()).orElseThrow();RefreshSession session=sessions.findById(jwt.getClaimAsString("sid")).orElseThrow();
    if(!u.active||session.revoked||session.expiresAt.isBefore(Instant.now())||!session.userId.equals(u.id))throw new IllegalStateException();
    var principal=new UsernamePasswordAuthenticationToken(u.id,null,List.of(new SimpleGrantedAuthority("ROLE_"+u.role)));SecurityContextHolder.getContext().setAuthentication(principal);
   }catch(Exception e){error(res,401,"La sesión expiró o el token no es válido.");return;}
   chain.doFilter(req,res);
  }},UsernamePasswordAuthenticationFilter.class);return http.build();
 }
 static void error(HttpServletResponse res,int status,String msg)throws IOException{res.setStatus(status);res.setContentType("application/json;charset=UTF-8");res.getWriter().write("{\"message\":\""+msg+"\"}");}
}
