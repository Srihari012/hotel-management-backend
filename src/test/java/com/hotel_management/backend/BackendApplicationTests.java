package com.hotel_management.backend;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BackendApplicationTests {

	static {
		// Load .env file before the Spring context initializes
		try {
			Dotenv dotenv = Dotenv.configure()
					.ignoreIfMissing() // If no .env, skip silently
					.load();

			dotenv.entries().forEach(entry ->
					System.setProperty(entry.getKey(), entry.getValue())
			);

			System.out.println("✅ .env variables loaded in test context");
		} catch (Exception e) {
			System.err.println("⚠️ Failed to load .env in test: " + e.getMessage());
		}
	}

	@Test
	void contextLoads() {
		System.out.println("✅ Spring Boot Test Context Loaded Successfully");
	}
}
