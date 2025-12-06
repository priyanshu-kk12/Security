package com.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
	
	
	@Bean
	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {

//	    http.authorizeHttpRequests((auth) -> auth.anyRequest().permitAll());
//		http.authorizeHttpRequests((auth) -> auth.anyRequest().denyAll());
		http.authorizeHttpRequests((auth) -> auth.requestMatchers("/myAccount","/myBalance","/myCard","/myLoan").authenticated()
				.requestMatchers("/myContact","/myNotice","/error").permitAll());
		    http.formLogin(e->e.disable());
		    http.httpBasic(hbc->hbc.disable());

	    return http.build();
	}


}
