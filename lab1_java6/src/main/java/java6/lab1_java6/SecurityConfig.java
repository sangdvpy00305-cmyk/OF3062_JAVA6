package java6.lab1_java6;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;

import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // PasswordEncoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    // UserDetailsService
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe) {

        String password = pe.encode("123");

        UserDetails user1 = User
                .withUsername("user@gmail.com")
                .password(password)
                .roles("USER")
                .build();

        UserDetails user2 = User
                .withUsername("admin@gmail.com")
                .password(password)
                .roles("ADMIN")
                .build();

        UserDetails user3 = User
                .withUsername("both@gmail.com")
                .password(password)
                .roles("USER","ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user1, user2, user3);
    }

    // SecurityFilterChain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // tắt CSRF và CORS
        http.csrf(config -> config.disable())
                .cors(config -> config.disable());

        // cho phép truy cập tất cả
        http.authorizeHttpRequests(config -> {
            config.requestMatchers("/poly/**").authenticated(); // cần login
            config.requestMatchers("/login/**").permitAll();
            config.anyRequest().permitAll();
        });

        // Form đăng nhập tùy biến
        http.formLogin(config -> {
            config.loginPage("/login/form");              // trang login của bạn
            config.loginProcessingUrl("/login/check");    // URL xử lý login
            config.defaultSuccessUrl("/login/success");   // login thành công
            config.failureUrl("/login/failure");          // login thất bại
            config.permitAll();

            config.usernameParameter("username");
            config.passwordParameter("password");
        });

// Remember me
        http.rememberMe(config -> {
            config.tokenValiditySeconds(3*24*60*60);
            config.rememberMeCookieName("remember-me");
            config.rememberMeParameter("remember-me");
        });

// Logout
        http.logout(config -> {
            config.logoutUrl("/logout");
            config.logoutSuccessUrl("/login/exit");
            config.clearAuthentication(true);
            config.invalidateHttpSession(true);
            config.deleteCookies("remember-me");
        });

        return http.build();
    }
}
