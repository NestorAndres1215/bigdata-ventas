package com.example.productor_ventas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ProductorVentasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductorVentasApplication.class, args);
	}

}
