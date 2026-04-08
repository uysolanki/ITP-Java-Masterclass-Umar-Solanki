package com.itp.shopping.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class MyWebSecurity// extends WebSecurityConfigurerAdapter
{
// @Override  //Authentication
//protected void configure(AuthenticationManagerBuilder auth) throws Exception 
//{
	 //InMemoryAuthentication
//	 auth.inMemoryAuthentication()
//		.withUser("jetha")
//		.password("jetha123")		// cleartext
//		.authorities("ADMIN")
//		.and()
//		.withUser("bagha")
//		.password("bagha123")		// cleartext
//		.authorities("USER");
//	 auth.authenticationProvider(myAuthenticationProvider());
//	 
//}
 
 	@Bean
 	public AuthenticationProvider myAuthenticationProvider() {
	DaoAuthenticationProvider daoAuthProvider=new DaoAuthenticationProvider();
	daoAuthProvider.setUserDetailsService(mySetUserDetailsService());
	daoAuthProvider.setPasswordEncoder(mySetPasswordEncoder());
	return daoAuthProvider;
}

 	@Bean
 	public PasswordEncoder mySetPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}

 	@Bean
 	public UserDetailsService mySetUserDetailsService() {
		return new MyUserDetailsService();
	}

//	@Override	//Authorisation
//	protected void configure(HttpSecurity http) throws Exception
//    {
//        http.authorizeRequests()
//        .antMatchers("/amazon/web/showProducts","/amazon/web/addProductForm").hasAnyAuthority("USER","ADMIN")
//        .antMatchers("/amazon/web/deleteProduct/**","/amazon/web/updateProductForm/**").hasAuthority("ADMIN")
//        .anyRequest().authenticated()
//        .and()
//        .formLogin().loginProcessingUrl("/login").successForwardUrl("/amazon/web/showProducts").permitAll()
//        .and()
//        .logout().logoutSuccessUrl("/login").permitAll()
//        .and()
//        .exceptionHandling().accessDeniedPage("/amazon/web/403")
//        .and()
//        .cors().and().csrf().disable();
//
//
//		
//	}
 
// 	@Bean
//	public PasswordEncoder getPasswordEncoder()
//	{
//		return NoOpPasswordEncoder.getInstance();
//	}

	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http.authenticationProvider(myAuthenticationProvider());
	        
	        http.authorizeRequests()
	        .requestMatchers("/amazon/web/showProducts","/amazon/web/addProductForm").hasAnyAuthority("USER","ADMIN")
	        .requestMatchers("/amazon/web/deleteProduct/**","/amazon/web/updateProductForm/**").hasAuthority("ADMIN")
	        .anyRequest().authenticated()
	        .and()
	        .formLogin().loginProcessingUrl("/login").successForwardUrl("/amazon/web/showProducts").permitAll()
	        .and()
	        .logout().logoutSuccessUrl("/login").permitAll()
	        .and()
	        .exceptionHandling().accessDeniedPage("/amazon/web/403")
	        .and()
	        .cors().and().csrf().disable();
	        return http.build();
	    }
}
