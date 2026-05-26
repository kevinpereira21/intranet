package intranet.com.intranet.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Temporarily disable CSRF for testing
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(
                                "/login",
                                "/access-denied",
                                "/assets/**",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/webjars/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/favicon.ico"
                        ).permitAll()
                        .requestMatchers(
                                "/api/invoices/**",
                                "/invoices/**",
                                "/notas/**"
                        ).hasAnyRole("ROOT", "COORDENADOR")
                        .requestMatchers(
                                "/api/material-shipments/**",
                                "/material-shipments/**",
                                "/envios-de-material/**",
                                "/reports/**"
                        ).hasAnyRole("ROOT", "COORDENADOR")
                        .requestMatchers(
                                "/api/drivers/**",
                                "/drivers/**",
                                "/motoristas/**",
                                "/drivers/shipments/**",
                                "/motoristas/entregas/**"
                        ).hasAnyRole("ROOT", "COORDENADOR", "MOTORISTA")
                        .requestMatchers(
                                "/api/contacts/**",
                                "/contacts/**",
                                "/contatos/**",
                                "/contacts/shipments/**",
                                "/contatos/entregas/**"
                        ).hasAnyRole("ROOT", "COORDENADOR", "CONTATO")
                        .requestMatchers(
                                "/api/political-parties/**",
                                "/political-parties/**",
                                "/partidos/**"
                        ).hasAnyRole("ROOT", "COORDENADOR")
                        .requestMatchers(
                                "/api/positions/**",
                                "/api/cargos/**",
                                "/positions/**",
                                "/cargos/**"
                        ).hasAnyRole("ROOT", "COORDENADOR")
                        .requestMatchers("/api/**").authenticated()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied")
                );

        return http.build();
    }
}
