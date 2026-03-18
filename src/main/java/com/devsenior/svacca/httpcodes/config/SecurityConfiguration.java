package com.devsenior.svacca.httpcodes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())// deshabilita seguridad CSRF, permite peticiones put post dleete
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/api/sample/**", "/api/global/**").permitAll()// pemrite todas las solicitudes GET
                        .requestMatchers(HttpMethod.POST, "/api/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/users/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                        .anyRequest().authenticated())// dice que todas las peticiones deben estar autenticadas
                .httpBasic(httpBasic -> {
                });// configura la autorizacion basic
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        var user = User.builder()
                .username("user")
                .password("$2a$12$7ZwqD4EFSrEey1lvje.CjOnk25Gn8OsN3ghSg5w2G8PHgPu6Wm3US")
                .roles("USER")
                .build();

        var admin = User.builder()
                .username("admin")
                .password("$2a$12$2PpbRKaqqdFKc5cBubkOG.3Z6UI1jTP7PkOsikeq82geXr.5I8/u2")
                .roles("USER", "ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user, admin);
    }
}
