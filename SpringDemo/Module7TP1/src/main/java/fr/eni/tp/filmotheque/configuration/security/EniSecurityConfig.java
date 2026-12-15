package fr.eni.tp.filmotheque.configuration.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
@EnableWebSecurity
public class EniSecurityConfig {

	@Bean
	UserDetailsManager userDetailsManager(DataSource datasource) {
		JdbcUserDetailsManager jdbcUserDetailManager = new JdbcUserDetailsManager(datasource);
		jdbcUserDetailManager.setUsersByUsernameQuery("SELECT email,password,1  FROM MEMBRE where email=?");
		jdbcUserDetailManager.setAuthoritiesByUsernameQuery(
				"SELECT m.email, r.ROLE  FROM MEMBRE m JOIN roles r ON r.IS_ADMIN = m.admin \r\n"
						+ "			WHERE m.email = ?");
		return jdbcUserDetailManager;
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.GET, "/", "/films", "/error").permitAll()
				.requestMatchers("/css/**", "/images/**").permitAll()

				.requestMatchers(HttpMethod.GET, "/avis/{idFilm}/creer").hasAnyRole("ADMIN", "MEMBRE")
				.requestMatchers(HttpMethod.POST, "/avis/{idFilm}/creer").hasAnyRole("ADMIN", "MEMBRE")


				.requestMatchers(HttpMethod.GET, "/films/creer").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST, "/films/creer").hasRole("ADMIN")

				.anyRequest().authenticated());

		http.formLogin(form -> {
			form.loginPage("/login").permitAll().defaultSuccessUrl("/session", true);
		});

		http.logout(logout -> logout.invalidateHttpSession(true).clearAuthentication(true).deleteCookies("JSESSIONID")
				.logoutRequestMatcher(PathPatternRequestMatcher.withDefaults().matcher("/logout")).logoutSuccessUrl("/")
				.permitAll());

		return http.build();
	}
}
