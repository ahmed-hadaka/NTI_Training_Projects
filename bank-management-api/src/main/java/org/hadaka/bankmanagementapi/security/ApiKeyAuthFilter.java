package org.hadaka.bankmanagementapi.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.web.filter.OncePerRequestFilter;

public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private static final String HEADER = "X-API-Key";
    private final AuthenticationManager manager;
    private final RestAuthenticationEntryPoint entryPoint;

    public ApiKeyAuthFilter(AuthenticationManager manager, RestAuthenticationEntryPoint entryPoint) {
        this.manager = manager;
        this.entryPoint = entryPoint;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String headerVal = request.getHeader(HEADER);
        if (headerVal == null || headerVal.isBlank()) {
            // No API key -> proceed to BasicAuthenticationFilter (DaoAuthenticationProvider)
            chain.doFilter(request, response);
            return;
        }

        try {
            Authentication verified = manager.authenticate(
                    new PreAuthenticatedAuthenticationToken("API_CLIENT",headerVal));

            SecurityContext ctx = SecurityContextHolder.createEmptyContext();
            ctx.setAuthentication(verified);
            SecurityContextHolder.setContext(ctx);

            chain.doFilter(request, response);

        } catch (AuthenticationException ex) {
            SecurityContextHolder.clearContext();
            entryPoint.commence(request,response,ex);
        }
    }
}
