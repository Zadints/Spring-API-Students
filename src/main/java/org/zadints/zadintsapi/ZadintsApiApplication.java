package org.zadints.zadintsapi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.zadints.zadintsapi.entity.account.RoleEntity;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.entity.account.UserProfileEntity;
import org.zadints.zadintsapi.enums.Permission;
import org.zadints.zadintsapi.repository.RoleRepository;
import org.zadints.zadintsapi.repository.UserRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Set;

@SpringBootApplication
public class ZadintsApiApplication {

	public static void main(String[] args) {

		SpringApplication.run(ZadintsApiApplication.class, args);


	}
/*

	@Bean
	CommandLineRunner init(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder){
		return args ->{
			RoleEntity devRole = RoleEntity.builder()
					.name("ADMIN")
					.hexColor("#0C8AE6w")
					.permission(Permission.ALL)
					.build();

			String hashedPassword =
					passwordEncoder.encode("MiPassword123");

			UserEntity owner = UserEntity.builder()
					.username("Nebuldev")
					.email("Mister@gmail.com")
					.password(hashedPassword)
					.countryCode("+51")
					.phone("984274513")
					.role(devRole)
					.build();

			roleRepository.save(devRole);
			userRepository.save(owner);

		};

	}*/
}
