package br.ufac.sgcmapi.seguranca;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class Seguranca {
    private final PerfilUsuarioService perfilUsuarioService;
    private final FiltroJwt filtroJwt;

    public Seguranca(
            PerfilUsuarioService perfilUsuarioService,
            FiltroJwt filtroJwt) {
        this.perfilUsuarioService = perfilUsuarioService;
        this.filtroJwt = filtroJwt;
    }

    @Bean
    AuthenticationManager authManager(AuthenticationConfiguration authConfig) {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    UserDetailsService udService() {
        return perfilUsuarioService;
    }

    @Bean
    BCryptPasswordEncoder passEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    DaoAuthenticationProvider authProvider() {
        var authProvider = new DaoAuthenticationProvider(udService());
        authProvider.setPasswordEncoder(passEncoder());
        return authProvider;
    }

    @Bean
    @Order(1)
    SecurityFilterChain swaggerFilterChain(HttpSecurity http) {
        http.securityMatcher(
            "/v3/api-docs/**", "/v3/api-docs*", "/swagger-ui/**",
            "/login", "/default-ui.css");
        http.formLogin(form -> form.defaultSuccessUrl("/swagger-ui/index.html"));
        http.csrf(csrf -> csrf.disable());
        http.authenticationProvider(authProvider());
        http.authorizeHttpRequests(
            autorizacao -> autorizacao.anyRequest().hasRole("ADMIN")
        );
        return http.build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain filterChain(HttpSecurity http) {
        // http.httpBasic(Customizer.withDefaults());
        http.cors(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());
        http.authenticationProvider(authProvider());
        http.sessionManagement(
            sessao -> sessao.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.exceptionHandling(excecao -> excecao
            .authenticationEntryPoint((requisicao, resposta, ex) ->
                resposta.setStatus(HttpStatus.UNAUTHORIZED.value()))
            .accessDeniedHandler((requisicao, resposta, ex) ->
                resposta.setStatus(HttpStatus.FORBIDDEN.value())));

        http.authorizeHttpRequests(
            autorizacao -> autorizacao
                .anyRequest().permitAll()
                // .requestMatchers("/autenticacao/**").permitAll()
                // .requestMatchers("/config/**").hasRole("ADMIN")
                // .anyRequest().authenticated()
        );

        http.addFilterBefore(filtroJwt, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
