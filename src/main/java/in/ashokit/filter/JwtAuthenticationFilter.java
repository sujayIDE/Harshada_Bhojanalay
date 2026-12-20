
package in.ashokit.filter;

import in.ashokit.service.AdminUserDetailsService;
import in.ashokit.service.CustomerUserDetailsService;
import in.ashokit.service.JwtService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AdminUserDetailsService adminUserDetailsService;

    @Autowired
    private CustomerUserDetailsService customerUserDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String jwtToken = authHeader.substring(7);

            try {
                String email = jwtService.extractEmail(jwtToken);
                String role = jwtService.extractRole(jwtToken);

                if (SecurityContextHolder.getContext().getAuthentication() == null) {

                    UserDetails userDetails;

                    if ("ADMIN".equals(role)) {

                        userDetails =
                                adminUserDetailsService.loadUserByUsername(email);

                    } else if ("CUSTOMER".equals(role)) {

                        userDetails =
                                customerUserDetailsService.loadUserByUsername(email);

                    } else {

                        throw new JwtException("Invalid user role");
                    }

                    if (jwtService.isTokenValid(
                            jwtToken, userDetails.getUsername())) {

                        UsernamePasswordAuthenticationToken authentication =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities()
                                );

                        authentication.setDetails(
                                new WebAuthenticationDetailsSource()
                                        .buildDetails(request)
                        );

                        SecurityContextHolder.getContext()
                                .setAuthentication(authentication);
                    }
                }

            } catch (JwtException | IllegalArgumentException |
                     UsernameNotFoundException exception) {

                SecurityContextHolder.clearContext();

                response.sendError(
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Invalid or expired JWT"
                );

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
