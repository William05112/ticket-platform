package com.example.ticketplatform.ticket_platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin@example.com")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();
        
        UserDetails operatore = User.builder()
                .username("operatore@example.com")
                .password(passwordEncoder().encode("operatore123"))
                .roles("USER")
                .build();
        
        UserDetails operatore2 = User.builder()
                .username("operatore2@example.com")
                .password(passwordEncoder().encode("operatore123"))
                .roles("USER")
                .build();
        
        UserDetails operatore3 = User.builder()
                .username("operatore3@example.com")
                .password(passwordEncoder().encode("operatore123"))
                .roles("USER")
                .build();
        
        return new InMemoryUserDetailsManager(admin, operatore, operatore2, operatore3);
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.disable())
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/", "/login", "/h2-console/**", "/test", "/test-simple").permitAll()
                .requestMatchers("/admin/debug", "/admin/debug-auth", "/admin/debug-service").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/operatore/**").hasRole("USER")
                .requestMatchers("/api/**").permitAll()
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .successHandler((request, response, authentication) -> {
                    System.out.println("DEBUG: Login successo per utente: " + authentication.getName());
                    System.out.println("DEBUG: Authorities: " + authentication.getAuthorities());
                    
                    if (authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                        System.out.println("DEBUG: Reindirizzamento admin a /admin/dashboard");
                        response.sendRedirect("/admin/dashboard");
                    } else {
                        System.out.println("DEBUG: Reindirizzamento operatore a /operatore/dashboard");
                        response.sendRedirect("/operatore/dashboard");
                    }
                })
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );
        
        return http.build();
    }
}