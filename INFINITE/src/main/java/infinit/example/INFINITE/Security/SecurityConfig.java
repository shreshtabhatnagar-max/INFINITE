package infinit.example.INFINITE.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/login","/api/req/user","/api/delete-null-education", "/api/user","/api/test").permitAll()
                        .anyRequest().authenticated().requestMatchers("/**").permitAll()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}

