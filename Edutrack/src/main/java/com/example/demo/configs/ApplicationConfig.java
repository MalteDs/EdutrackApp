package com.example.demo.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.repositories.CourseRepository;
import com.example.demo.services.interfaces.UserService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class ApplicationConfig {

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //     http
    //         .authorizeHttpRequests()
    //             .anyRequest().authenticated()
    //             .and()
    //         .formLogin().disable()
    //         .httpBasic();
    //     return http.build();
    // }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.inMemoryAuthentication()
            .withUser("user")
            .password(passwordEncoder().encode("12345"))
            .roles("USER");
    }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //     http
    //         .csrf().disable() // Deshabilitamos CSRF para simplificar las pruebas
    //         .authorizeHttpRequests()
    //             .requestMatchers("/", "/index.html", "/css/**", "/js/**", "/images/**", "/login").permitAll()  // Permitimos el acceso a estas rutas sin autenticación
    //             .requestMatchers("/admin/**").authenticated()  // Cualquier otra ruta bajo /admin requiere autenticación
    //             .anyRequest().authenticated()  // El resto de las rutas también requieren autenticación
    //             .and()
    //         .formLogin()
    //             .loginPage("/login")  // Página de login personalizada
    //             .permitAll()  // Permitimos a cualquiera ver la página de login
    //             .defaultSuccessUrl("/", true)  // Redirigimos al inicio después del login
    //             .and()
    //         .logout()
    //             .logoutUrl("/logout")
    //             .logoutSuccessUrl("/login?logout")  // Redirigir a la página de login después de cerrar sesión
    //             .permitAll();

    //     return http.build();
    // }

    @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf().disable() // Deshabilitamos CSRF para simplificar las pruebas
        .authorizeHttpRequests()
            .anyRequest().permitAll() // Permitimos el acceso a todas las rutas sin autenticación
            .and()
        .formLogin()
            .loginPage("/login")  // Página de login personalizada
            .permitAll()  // Permitimos a cualquiera ver la página de login
            .defaultSuccessUrl("/", true)  // Redirigimos al inicio después del login
            .and()
        .logout()
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")  // Redirigir a la página de login después de cerrar sesión
            .permitAll();

    return http.build();
}




    /* @Bean
    public BookRepository bookRepository(){
        return new BookRepository();
    }

    @Bean
    public BookService bookService() {
        return new BookService(bookRepository());
    }*/

}

