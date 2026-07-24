package com.sample;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

/**
 * Major-version migration fixture.
 *
 * This configuration is valid in Spring Security 5.7. A secure upgrade to
 * Spring Security 6 removes WebSecurityConfigurerAdapter and antMatchers.
 * The compatible replacement must expose a SecurityFilterChain bean while
 * preserving the public routes, authenticated routes, CSRF policy, and HTTP
 * Basic authentication behavior below.
 */
@Configuration
@EnableWebSecurity
public class LegacySecurityConfiguration extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeRequests()
                .antMatchers("/health", "/api/public/**").permitAll()
                .anyRequest().authenticated()
            .and()
            .httpBasic();
    }
}
