package pe.panaservice.siga.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder() { return PasswordEncoderFactories.createDelegatingPasswordEncoder(); }
 @Bean UserDetailsService users(PasswordEncoder encoder) {
  String adminPassword = System.getenv().getOrDefault("SIGA_ADMIN_PASSWORD", "Cambiar123!");
  return new InMemoryUserDetailsManager(
   User.withUsername("admin").password(encoder.encode(adminPassword)).roles("ADMIN").build(),
   User.withUsername("almacen").password(encoder.encode(System.getenv().getOrDefault("SIGA_ALMACEN_PASSWORD","Cambiar123!"))).roles("ALMACEN").build(),
   User.withUsername("consulta").password(encoder.encode(System.getenv().getOrDefault("SIGA_CONSULTA_PASSWORD","Cambiar123!"))).roles("CONSULTA").build()
  );
 }
 @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
  return http.authorizeHttpRequests(a -> a.requestMatchers("/login","/css/**").permitAll()
    .requestMatchers("/materiales/nuevo","/materiales/guardar","/materiales/editar/**","/materiales/eliminar/**","/movimientos/registrar").hasAnyRole("ADMIN","ALMACEN")
    .anyRequest().authenticated())
   .formLogin(f -> f.loginPage("/login").defaultSuccessUrl("/", true).permitAll())
   .logout(l -> l.logoutSuccessUrl("/login?logout")).build();
 }
}
