package fr.eni.demo.configuration.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class EniSecurityConfig {

	// @Bean
	/*
	 * InMemoryUserDetailsManager userDetailsManager() {
	 * 
	 * PasswordEncoder pwdEncoder =
	 * PasswordEncoderFactories.createDelegatingPasswordEncoder(); String
	 * encoded_pwd = pwdEncoder.encode("Password");
	 * 
	 * UserDetails annelise =
	 * User.builder().username("abaille@campus-eni.fr").password(encoded_pwd)
	 * .roles("FORMATEUR", "EMPLOYE").build(); UserDetails stephane =
	 * User.builder().username("sgobin@campus-eni.fr").password(encoded_pwd)
	 * .roles("ADMIN", "FORMATEUR", "EMPLOYE").build(); UserDetails julien =
	 * User.builder().username("jtrillard@campus-eni.fr").password("encoded_pwd")
	 * .roles("FORMATEUR", "EMPLOYE").build(); UserDetails servane =
	 * User.builder().username("sdautais@campus-eni.fr").password("encoded_pwd")
	 * .roles("EMPLOYE").build(); return new InMemoryUserDetailsManager(annelise,
	 * stephane, julien, servane);
	 * 
	 * 
	 * }
	 */

	@Bean
	UserDetailsManager userDetailsManager(DataSource datasource) {
		JdbcUserDetailsManager jdbcusermanager = new JdbcUserDetailsManager(datasource);
		jdbcusermanager.setUsersByUsernameQuery("select pseudo, password, 1 from utilisateur where pseudo=? ");
		jdbcusermanager.setAuthoritiesByUsernameQuery("select pseudo, role from roles  where pseudo=? ");
		return jdbcusermanager;
	}

	@Bean
	SecurityFilterChain  filterchain(HttpSecurity http)
	{
		http.authorizeHttpRequests(auth -> {
			auth.requestMatchers(HttpMethod.GET,"/formateurs").hasAnyRole("EMPLOYE","FORMATEUR","ADMIN")
			.requestMatchers(HttpMethod.GET,"/formateurs/detail").hasAnyRole("FORMATEUR","ADMIN")
			.requestMatchers(HttpMethod.POST,"/formateurs/detail").hasAnyRole("FORMATEUR","ADMIN")
			.requestMatchers(HttpMethod.POST,"/formateurs/creer").hasAnyRole("ADMIN")
					.requestMatchers("/contexte/SessionEtRequest").hasAnyRole("ADMIN");
			
			
			auth.requestMatchers("/*").permitAll();
			auth.requestMatchers("/css/*").permitAll();
			auth.requestMatchers("/images/*").permitAll();
			auth.anyRequest().denyAll();
		});
		http.formLogin(Customizer.withDefaults());
		return http.build();
	}

}