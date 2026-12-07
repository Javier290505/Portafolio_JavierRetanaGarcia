/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Portafolio_JavierRetanaGarcia.config;

import Portafolio_JavierRetanaGarcia.service.RutaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final RutaService rutaService;

    public SecurityConfig(RutaService rutaService) {
        this.rutaService = rutaService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        var rutas = rutaService.getRutas();

        http.authorizeHttpRequests(auth -> {

            auth.requestMatchers(
                    "/css/**",
                    "/js/**",
                    "/img/**",
                    "/webjars/**",
                    "/login",
                    "/error"
            ).permitAll();

            for (var ruta : rutas) {

                if (ruta.isRequiereRol()) {

                    if (ruta.getRol() != null) {
                        auth.requestMatchers(ruta.getRuta())
                                .hasRole(ruta.getRol().getRol());
                    } else {
                        auth.requestMatchers(ruta.getRuta())
                                .denyAll();
                    }

                } else {

                    auth.requestMatchers(ruta.getRuta())
                            .permitAll();
                }
            }

            auth.anyRequest().authenticated();

        });

        http.formLogin(form -> form
                .defaultSuccessUrl("/", true)
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
        );

        return http.build();
    }
}
