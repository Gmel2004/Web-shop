package com.webshop;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class WebShop {

	public static void main(String[] args) {
		SpringApplication.run(WebShop.class, args);
	}

	@Bean
	public CommandLineRunner openBrowser() {
		return args -> {
			try {
				Thread.sleep(2000);
				String url = "http://localhost:8080/swagger-ui.html";
				if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
					Desktop.getDesktop().browse(new URI(url));
				}
				System.out.print("http://localhost:8080/swagger-ui.html");
			} catch (Exception e) {
				// Silent fail
			}
		};
	}
}
