package com.jone.backfront.authentication;

import static org.springframework.http.HttpMethod.POST;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.jone.backfront.authentication.impl.UserDetailsServiceImpl;
import com.jone.backfront.authentication.jwt.JwtFilters;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableWebMvc
@RequiredArgsConstructor
public class SecurityConfig {
	private final JwtFilters jwtFilters;
	private final UserDetailsServiceImpl userDetailsServiceImpl;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http.cors(Customizer.withDefaults())
		    .csrf(AbstractHttpConfigurer::disable)
		    .addFilterBefore(jwtFilters, UsernamePasswordAuthenticationFilter.class)
		    .authorizeHttpRequests(requests -> requests
		    		.requestMatchers("/api/web/**", "/images/**", "/css/**", "/api/web/jwt").permitAll()
		    		.requestMatchers("/api/admin/for-admin-manager").hasAnyRole("ADMIN", "MANAGER")
		    		.requestMatchers(POST, "/api/admin/**").hasAnyRole("ADMIN", "MANAGER", "STAFF")
		    		.requestMatchers("/api/admin/for-staff").hasRole("STAFF")
		    		.requestMatchers("/api/admin/for-admin").hasRole("ADMIN")
		    		.requestMatchers("/api/admin/for-manager").hasRole("MANAGER")
		    		.requestMatchers("/api/admin/movie-edit", "/api/admin/delete-movie").hasRole("ADMIN")
		    		.anyRequest().authenticated()
//		    		.logout(log -> log
//		    				.logoutUrl("/api/web/logout")
//		    				//.addLogoutHandler(new SecurityContextLogoutHandler())
//		    				.logoutSuccessHandler((req, res, auth) -> {
//		    			        res.setStatus(HttpServletResponse.SC_OK);
//		    			    })
		    );
		return http.build();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
	
	@Bean
	public AuthenticationProvider getAuthenticationProvider() {
		DaoAuthenticationProvider dao = new DaoAuthenticationProvider(userDetailsServiceImpl);
		dao.setPasswordEncoder(passwordEncoder());
		return dao;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
}
