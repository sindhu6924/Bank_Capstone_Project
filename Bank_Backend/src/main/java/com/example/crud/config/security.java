package com.example.crud.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.crud.security.JwtAuthenticationFilter;
import com.example.crud.security.userServiceSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class security {
	
	userServiceSecurity userservice;
	JwtAuthenticationFilter jwtAuthFilter;
	
	public security(userServiceSecurity userservice,JwtAuthenticationFilter jwtAuthFilter) {
		this.userservice=userservice;
		this.jwtAuthFilter=jwtAuthFilter;
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		 http.cors(cors -> cors.configurationSource(corsConfigurationSource())).csrf(csrf->csrf.disable()).formLogin(form->form.disable()).httpBasic(basic->basic.disable())
		 .authorizeHttpRequests(auth -> auth
				    .requestMatchers("/api/auth/**", "/public/**").permitAll()
				    .requestMatchers("/api/admin/**").hasRole("ADMIN")
				    .requestMatchers("/api/deals/**").hasAnyRole("USER", "ADMIN")
				    .anyRequest().authenticated()
				)

 .sessionManagement(session ->
				      session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				    		  )
		 .authenticationProvider(daoAuthenticationProvider()).addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(List.of("http://localhost:4200"));
	    config.setAllowedMethods(
	        List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
	    );
	    config.setAllowedHeaders(List.of("*"));
	    config.setExposedHeaders(List.of("*"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);
	    return source;
	}


	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider d=new DaoAuthenticationProvider(userservice);
		d.setPasswordEncoder(passwordEncoder());
		return d;
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
	
	

}
