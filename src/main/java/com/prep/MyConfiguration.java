package com.prep;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;

@SuppressWarnings("deprecation")
@Configuration
@EnableWebSecurity
public class MyConfiguration extends WebSecurityConfigurerAdapter {

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.inMemoryAuthentication().withUser("Ajay").password("$2a$13$0gJRiBqzMvLWnD/.jqzhqOjVmt4OsPvVvNEfm6iX.GtiyePKs7iia").roles("Student").
		and().withUser("Nisha").password("$2a$13$7MV2x8CGl0UiH9X4PG7Mb.CtIg42TogqrhCSMMfW8KAelqeua4AeW").roles("Trainer").and()
		.withUser("Priya").password("$2a$13$N2yrQ4mqj6Bm5lyFAWT8KeMTafgres8DdnGCj.7sZkLVTnTUCfN7y").roles("Manager");
	}
	

//	@Bean
//	public PasswordEncoder getPassword() {
//		return NoOpPasswordEncoder.getInstance();        //nooperation
//	}
	
	@Bean
	public PasswordEncoder getPass() {
		return new BCryptPasswordEncoder(12);
	}
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {

		http.authorizeRequests().antMatchers("/onesoft/getManager").hasRole("Manager");
//		http.authorizeRequests().antMatchers("/onesoft/*").hasRole("Manager"); it cuts the next one
		http.authorizeRequests().antMatchers("/onesoft/getTrainer").hasAnyRole("Trainer","Manager");
		http.authorizeRequests().antMatchers("/onesoft/getStudent").permitAll().and().formLogin();
	}

}

