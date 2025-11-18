package com.example.ee_lektion_6Test;

import org.springframework.boot.SpringApplication;

public class TestEeLektion6TestApplication {

	public static void main(String[] args) {
		SpringApplication.from(EeLektion6TestApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
