package com.example.ee_lektion_6Test;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class EeLektion6TestApplicationTests {

	@Test
	void contextLoads() {
	}

}
