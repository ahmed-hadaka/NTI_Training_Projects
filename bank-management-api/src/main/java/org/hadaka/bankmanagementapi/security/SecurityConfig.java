package org.hadaka.bankmanagementapi.security;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.expression.method.DefaultMethodSecurityExpressionHandler;
import org.springframework.security.access.expression.method.MethodSecurityExpressionHandler;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


     //Role-Grouping via RoleHierarchy:
    @Bean
    public RoleHierarchy roleHierarchy() {
        return RoleHierarchyImpl.withDefaultRolePrefix()
                .role("ADMIN").implies("EMPLOYEE")
                .role("EMPLOYEE").implies("CUSTOMER")
                .build();
    }


    // Ensures @PreAuthorize, @PostAuthorize, @PreFilter, and @PostFilter honor RoleHierarchy.
    // static -> to be registered before the method-security proxy created.
    @Bean
    public static MethodSecurityExpressionHandler methodSecurityExpressionHandler(RoleHierarchy roleHierarchy) {
        DefaultMethodSecurityExpressionHandler handler = new DefaultMethodSecurityExpressionHandler();
        handler.setRoleHierarchy(roleHierarchy);
        return handler;
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService uds, PasswordEncoder encoder) {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(uds);
        provider.setPasswordEncoder(encoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            DaoAuthenticationProvider daoProvider,
            ApiKeyAuthenticationProvider apiKeyProvider) {
        return new ProviderManager(List.of(daoProvider, apiKeyProvider));
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationManager manager,
            RestAuthenticationEntryPoint entryPoint,
            RestAccessDeniedHandler accessDeniedHandler) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
//                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationManager(manager)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler(accessDeniedHandler)
                )
                .authorizeHttpRequests(auth -> auth
                        // auth paths
                        .requestMatchers(HttpMethod.POST, "/api/auth/register", "/api/auth/login").anonymous()

                        // users paths
                        .requestMatchers(HttpMethod.GET, "/api/users/{id}").hasRole("CUSTOMER")
                        .requestMatchers("/api/users/**").hasRole("ADMIN")

                        // accounts paths
                        .requestMatchers(HttpMethod.POST, "/api/accounts").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/accounts/search").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/accounts").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/accounts/visible").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/accounts/{id}").hasRole("CUSTOMER")

                        // transfers paths
                        .requestMatchers(HttpMethod.POST, "/api/transfers/**").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/transfers/{id}").hasRole("CUSTOMER")

                        .anyRequest().denyAll()
                )
                .httpBasic(basic -> basic.authenticationEntryPoint(entryPoint))
                .addFilterBefore(new ApiKeyAuthFilter(manager,entryPoint), BasicAuthenticationFilter.class)
                .build();
    }
}
