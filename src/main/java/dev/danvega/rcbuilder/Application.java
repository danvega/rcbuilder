package dev.danvega.rcbuilder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class Application {

	static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	/*
	Spring Boot's auto-configuration (RestClientAutoConfiguration) creates a RestClient.Builder bean for you
	The actual implementation is an internal class `DefaultRestClientBuilder.class`
	When you inject RestClient.Builder, Spring gives you that pre-configured instance
	 */
	@Bean
	CommandLineRunner commandLineRunner (RestClient.Builder builder) {
		return args -> {
			//RestClient client = RestClient.create("https://jsonplaceholder.typicode.com");

			/*
			Why inject the Builder instead of calling RestClient.create()?
			The auto-configured builder comes preloaded with useful stuff:

			Any RestClientCustomizer beans you've defined
			Message converters from your classpath (Jackson, etc.)
			Observability/metrics integration if you have those dependencies
			Connection pool settings
			 */
			RestClient client = builder.baseUrl("https://jsonplaceholder.typicode.com").build();

			String body = client.get()
					.uri("/todos/1")
					.retrieve()
					.body(String.class);

			System.out.println(body);
		};
	}

}
