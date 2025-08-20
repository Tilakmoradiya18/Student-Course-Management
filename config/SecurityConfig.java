package student_management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
 
import student_management.service.CustomUserDetailsService;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        return new CustomUserDetailsService();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(List.of(authProvider));
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .antMatchers("/auth/login", "/auth/logout", "/users/register").permitAll() 
                
                .antMatchers(HttpMethod.GET, "/courses/**").hasAnyRole("ADMIN", "PROFESSOR", "STUDENT")
                .antMatchers(HttpMethod.GET, "/professors/**").hasAnyRole("ADMIN", "PROFESSOR", "STUDENT")
                .antMatchers(HttpMethod.GET, "/students/**").hasAnyRole("ADMIN", "PROFESSOR", "STUDENT")

                .antMatchers(HttpMethod.POST, "/courses/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.PUT, "/courses/**").hasRole("ADMIN")  
                .antMatchers(HttpMethod.DELETE, "/courses/**").hasRole("ADMIN")  

                .antMatchers(HttpMethod.POST, "/professors/**").hasAnyRole("ADMIN","PROFESSOR") 
                .antMatchers(HttpMethod.PUT, "/professors/**").hasAnyRole("ADMIN","PROFESSOR")  
                .antMatchers(HttpMethod.DELETE, "/professors/**").hasRole("ADMIN")  

                .antMatchers(HttpMethod.POST, "/students/**").hasAnyRole("ADMIN","STUDENT")
                .antMatchers(HttpMethod.PUT, "/students/**").hasAnyRole("ADMIN","STUDENT")  
                .antMatchers(HttpMethod.DELETE, "/students/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            .sessionManagement().sessionFixation().newSession()
            .and()
            .formLogin().disable();

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

