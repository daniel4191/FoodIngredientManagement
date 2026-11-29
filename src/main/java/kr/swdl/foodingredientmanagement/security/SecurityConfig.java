package kr.swdl.foodingredientmanagement.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final AppAccessDeniedHandler appAccessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth ->
                auth
                        .requestMatchers(
                                "/loginView",
                                "/css/**",
                                "/js/**"
                        ).permitAll()
                        .requestMatchers("/join").hasRole("HQ_ADMIN")
                        .requestMatchers("/hq/admin/**").hasRole("HQ_ADMIN")
                        .requestMatchers("/hq/**", "/api/*/hq/**").hasAnyRole("HQ")
                        .requestMatchers("/store/**", "/api/*/store/**").hasAnyRole("STORE")
                        .anyRequest().authenticated()
        );
        http.formLogin(form ->
                form.loginPage("/loginView")
                        .failureUrl("/loginView?error=true")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/",true)
                        .permitAll()
        );
        http.exceptionHandling(exception ->
                exception.accessDeniedHandler(appAccessDeniedHandler)
        );
        return http.build();
    }
}
