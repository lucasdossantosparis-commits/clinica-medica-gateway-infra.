package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http
                // Desabilita o CSRF porque usaremos tokens JWT
                .csrf(csrf -> csrf.disable())
                // Define quais rotas são públicas ou protegidas
                .authorizeExchange(exchanges -> exchanges
                        // Permite que qualquer um acesse o endpoint de login/auth do Admin
                        .pathMatchers("/api/admin/auth/**").permitAll()
                        // Qualquer outra requisição para qualquer microsserviço exige autenticação
                        .anyExchange().authenticated()
                );

        return http.build();
    }
}