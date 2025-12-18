package com.asustec.gestionvente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.asustec.gestionvente.model.Users;
import com.asustec.gestionvente.repositories.UsersRepository;


@SpringBootApplication
public class GestionVenteApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionVenteApplication.class, args);
	}
	
	@Bean
	CommandLineRunner initUser(UsersRepository repo, PasswordEncoder encoder) {
	    return args -> {
	        if (repo.findByLogin("admin") == null) {
	            Users u = new Users();
	            u.setLogin("admin");
	            u.setPass(encoder.encode("1234"));
	            repo.save(u);
	            System.out.println("Utilisateur admin créé (password = 1234)");
	        } else {
	            System.out.println("Utilisateur admin existe déjà");
	        }
	    };
	}


}
