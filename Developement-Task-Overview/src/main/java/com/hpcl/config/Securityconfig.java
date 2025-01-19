package com.hpcl.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.session.HttpSessionEventPublisher;

@Configuration
@EnableWebSecurity
public class Securityconfig extends WebSecurityConfigurerAdapter {
	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers("/resources/**", "/static/**", "/css/**", "/js/**", "/img/**");
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		
		http.authorizeRequests().antMatchers("/","/getBord").permitAll()
		        .antMatchers("/home2/**").permitAll()
				.antMatchers("/pushnotification")
				.hasAnyAuthority("Admin","Normaluser").antMatchers("/", "/css/**", "/js/**", "/images/**", "/img/**")
				.permitAll().antMatchers("/").hasAnyAuthority("Admin","Normaluser").antMatchers("/adminpage").hasAnyAuthority("Admin")
				.antMatchers("/error", "/CAlogin","/home", "/authresponse", "*/static/*", "/logoff").permitAll()
				.anyRequest()
				.authenticated()
				.and()
	            .httpBasic()
				.and()
				.formLogin()
				.loginPage("/login")
				.defaultSuccessUrl("/home", true).permitAll().and().formLogin()
				.failureUrl("/unauthrise").and().logout().logoutUrl("/logoff")
				.invalidateHttpSession(true).clearAuthentication(true).permitAll()
				.deleteCookies("JSESSIONID", "SESSION").logoutSuccessUrl("/logout").permitAll().and()
				.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
				.invalidSessionUrl("/logout");
 
		
	}
	 
	 
	@Autowired
	private AuthProvider authProvider;

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		System.out.println("::::::::::::::::" + auth.toString());
		auth.authenticationProvider(authProvider);
		System.out.println("AuthPrvider   ::::::::::::::::" + authProvider.toString());
	}

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

	@Bean
	public HttpSessionEventPublisher httpSessionEventPublisher() {
		return new HttpSessionEventPublisher();
	}
	
	
	
}
