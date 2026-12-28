package com.tromba.teste.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.tromba.teste.entities.User;
import com.tromba.teste.repository.UserRepository;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public void run(String... args) throws Exception {
		
		User u1 = new User(null, "Joao", "Joao@gmail.com", "098972875", "123123123123123123");
		User u2 = new User(null, "Pedro", "Pedro@gmail.com", "2837298374", "543256t6");
		
		userRepository.saveAll(Arrays.asList(u1, u2));
		
	}
}
