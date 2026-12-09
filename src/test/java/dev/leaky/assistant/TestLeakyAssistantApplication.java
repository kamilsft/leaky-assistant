package dev.leaky.assistant;

import org.springframework.boot.SpringApplication;

public class TestLeakyAssistantApplication {

	public static void main(String[] args) {
		SpringApplication.from(LeakyAssistantApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
