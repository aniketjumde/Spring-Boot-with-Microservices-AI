package com.tca.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class MyApplicationSecurity {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(
                        authorize -> authorize
                                    .requestMatchers(HttpMethod.GET,"/{id}","/books").hasAnyRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/{id}").hasAnyRole("ADMIN")
                                .requestMatchers("/create").hasAnyRole("MANAGER")

                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/books", true));  // Authentication will be happen through Login Page(Web Page)

        http.csrf(csrf->csrf.disable()); // Cross-Site Request Forgery

        return http.build();
    }

    @Bean
    public UserDetailsService getUserDetailsService(){

        UserDetails admin= User.builder()
                .username("sachin")
                .password(passwordEncoder().encode("sachin@123"))
                .roles("ADMIN")
                .build();

        UserDetails manager=User.builder()
                .username("rutik")
                .password(passwordEncoder().encode("rutik@123"))
                .roles("MANAGER")
                .build();

        return new InMemoryUserDetailsManager(admin,manager);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
