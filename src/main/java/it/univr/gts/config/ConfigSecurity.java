package it.univr.gts.config;

import it.univr.gts.model.Role;
import it.univr.gts.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfigSecurity {

    //codifica la password con l'algoritmo BCrypt così da non salvarla in chiaro nel DB
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //la mappatura serve a dire a Spring Security come recuperare i dati dell'utente dal DB e come mappare l'oggetto User del mio DB in un oggetto UserDetails di Spring Security dove aggiunge le informazioni necessarie per l'autenticazione e l'autorizzazione dell'utente come i flag di account non scaduto, account non bloccato, credenziali non scadute e abilitazione dell'utente
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> userRepository.findByUsername(username)
                .map(u -> User.withUsername(u.getUsername()) //mappo l'oggetto User del mio DB in un oggetto UserDetails di Spring Security
                        .password(u.getPassword())
                        .roles(u.getRole().name())
                        .build())//costruisco l'oggetto UserDetails con i dati dell'utente recuperato dal DB
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }


    /**
     * Configura le regole di accesso agli URL per ruolo, il form di login
     * e il logout. Tutto ciò che non è elencato richiede autenticazione.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/", "/login", "/css/**", "/js/**").permitAll()
                .requestMatchers("/ShipmentManager/**").hasRole("SHIPMENT_MANAGER")
                .requestMatchers("/GoodsGuardian/**").hasRole("GOODS_GUARDIAN")
                .requestMatchers("/Consumer/**").hasRole("CONSUMER")
                .requestMatchers("/CertificationAuthority/**").hasRole("CERTIFICATION_AUTHORITY")
                .requestMatchers("/IoTOfficer/**").hasRole("IOT_OFFICER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")//data la pagina di login personalizzata
                .successHandler((request, response, authentication) -> {//e il successo del login
                    String targetUrl = authentication.getAuthorities().stream()
                        .map(a -> a.getAuthority().replace("ROLE_", ""))//tolgo il prefisso "ROLE_" dal ruolo dell'utente
                        .map(Role::valueOf)//trasformo la stringa nel valore del enum
                        .map(Role::getHomeUrl)//ottengo la stringa del url
                        .findFirst()//per trovare la sua home page in base al ruolo
                        .orElse("/");//se non trova il ruolo, reindirizza a una pagina di default
                    response.sendRedirect(targetUrl);
                })
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}