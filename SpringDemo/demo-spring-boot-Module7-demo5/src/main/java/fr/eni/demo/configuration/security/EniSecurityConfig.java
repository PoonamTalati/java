package fr.eni.demo.configuration.security;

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
		JdbcUserDetailsManager jdbcusermanager = new JdbcUserDetailsManager(datasource);
		jdbcusermanager.setUsersByUsernameQuery("select pseudo, password, 1 from utilisateur where pseudo=? ");
		jdbcusermanager.setAuthoritiesByUsernameQuery("select pseudo, role from roles  where pseudo=? ");
		return jdbcusermanager;
	}

	@Bean
	SecurityFilterChain  filterchain(HttpSecurity http)
	{
		http.authorizeHttpRequests(auth -> {
			auth.requestMatchers(HttpMethod.GET, "/formateurs").hasAnyRole("EMPLOYE", "FORMATEUR", "ADMIN")
					.requestMatchers(HttpMethod.GET, "/formateurs/detail").hasAnyRole("FORMATEUR", "ADMIN")
					.requestMatchers(HttpMethod.POST, "/formateurs/detail").hasAnyRole("FORMATEUR", "ADMIN")
					.requestMatchers(HttpMethod.GET, "/formateurs/detail/data", "/formateurs/detail/variable",
							"/formateurs/detail/variable/*")
					.hasAnyRole("FORMATEUR", "ADMIN").requestMatchers(HttpMethod.POST, "/formateurs/cours")
					.hasAnyRole("FORMATEUR", "ADMIN").requestMatchers(HttpMethod.GET, "/formateurs/creer")
					.hasRole("ADMIN").requestMatchers(HttpMethod.POST, "/formateurs/creer").hasRole("ADMIN")
					.requestMatchers("/contexte/SessionEtRequest").hasRole("ADMIN").requestMatchers("/error")
					.permitAll().requestMatchers("/", "/login", "/css/**", "/images/**").permitAll().anyRequest()
					.denyAll();
		});
		http.formLogin(form -> {
			form.loginPage("/login").permitAll();
			form.defaultSuccessUrl("/");
		});
		http.logout(logout -> {
			logout.invalidateHttpSession(true).clearAuthentication(true).deleteCookies("JSESSIONID")
					.logoutRequestMatcher(PathPatternRequestMatcher.withDefaults().matcher("/logout"))
					.logoutSuccessUrl("/").permitAll();

		});

		return http.build();
	}

}