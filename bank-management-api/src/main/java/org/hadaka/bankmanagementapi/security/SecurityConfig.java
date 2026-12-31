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
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableMethodSecurity
public class SecurityConfig implements WebMvcConfigurer {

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


    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        configurer
                .usePathSegment(1)
                .addSupportedVersions("1.0", "2.0")
                .setDefaultVersion("1.0");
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

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(uds);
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
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationManager(manager)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler(accessDeniedHandler)
                )
                .authorizeHttpRequests(auth -> auth
                        // auth paths
                        .requestMatchers(HttpMethod.POST,
                                "/api/{version}/auth/register", "/api/{version}/auth/login").anonymous()

                        // users paths
                        .requestMatchers(HttpMethod.GET, "/api/{version}/users/{id}").hasRole("CUSTOMER")
                        .requestMatchers("/api/{version}/users/**").hasRole("ADMIN")

                        // accounts paths
                        .requestMatchers(HttpMethod.POST, "/api/{version}/accounts").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/{version}/accounts/search").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/{version}/accounts").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/{version}/accounts/visible").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/{version}/accounts/{id}").hasRole("CUSTOMER")

                        // transfers paths
                        .requestMatchers(HttpMethod.POST, "/api/{version}/transfers/**").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/{version}/transfers/{id}").hasRole("CUSTOMER")

                        .anyRequest().denyAll()
                )
                .httpBasic(basic -> basic.authenticationEntryPoint(entryPoint))
                .addFilterBefore(new ApiKeyAuthFilter(manager,entryPoint), BasicAuthenticationFilter.class)
                .build();
    }
}
