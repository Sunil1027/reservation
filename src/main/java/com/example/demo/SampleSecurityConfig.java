package com.example.demo;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity

public class SampleSecurityConfig {
	@Autowired
	private DataSource dataSource;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)
	        throws Exception {
		http.csrf(csrf -> csrf.disable());
	    http.authorizeHttpRequests(auth -> auth
	            .requestMatchers("/login").permitAll()
	            .anyRequest().authenticated());

	    http.formLogin(form -> form
	            .loginPage("/login")
	            .defaultSuccessUrl("/reservation", true)
	            .permitAll());

	    http.logout(logout -> logout.permitAll());

	    return http.build();
	}
	
	@Bean
	public UserDetailsManager userDetailsManager() {

	    UserDetails user = User.withDefaultPasswordEncoder()
	            .username("admin")
	            .password("1234")
	            .roles("USER")
	            .build();

	    return new InMemoryUserDetailsManager(user);
	}
}
