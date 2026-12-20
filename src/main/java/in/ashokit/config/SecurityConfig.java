
package in.ashokit.config;

import in.ashokit.filter.JwtAuthenticationFilter;
import in.ashokit.service.AdminUserDetailsService;
import in.ashokit.service.CustomerUserDetailsService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            @Qualifier("adminAuthenticationProvider")
            AuthenticationProvider adminAuthenticationProvider,
            @Qualifier("customerAuthenticationProvider")
            AuthenticationProvider customerAuthenticationProvider,
            JwtAuthenticationFilter jwtAuthenticationFilter)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authenticationProvider(adminAuthenticationProvider)
                .authenticationProvider(customerAuthenticationProvider)

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpStatus.UNAUTHORIZED.value());
                            response.setContentType("application/json");
                            response.getWriter().write(
                                    "{\"status\":401,\"error\":\"Unauthorized\",\"message\":\"Authentication required\"}"
                            );
                        })
                )

                .authorizeHttpRequests(auth -> auth

                        // Admin login - public
                        .requestMatchers("/api/admin/login").permitAll()

                        // Customer login and registration - public
                        .requestMatchers(
                                "/api/customer/login",
                                "/api/customer/saveCustomer"
                        ).permitAll()

                        // Admin APIs - ADMIN only
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        // Customer APIs - CUSTOMER only
                        .requestMatchers("/api/customer/**").hasRole("CUSTOMER")

                        // Other APIs - public for now
                        .anyRequest().permitAll()
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            @Qualifier("adminAuthenticationProvider")
            AuthenticationProvider adminAuthenticationProvider,
            @Qualifier("customerAuthenticationProvider")
            AuthenticationProvider customerAuthenticationProvider) {

        return new ProviderManager(
                List.of(
                        adminAuthenticationProvider,
                        customerAuthenticationProvider
                )
        );
    }

    @Bean
    public AuthenticationProvider adminAuthenticationProvider(
            AdminUserDetailsService adminUserDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(adminUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public AuthenticationProvider customerAuthenticationProvider(
            CustomerUserDetailsService customerUserDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customerUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}
