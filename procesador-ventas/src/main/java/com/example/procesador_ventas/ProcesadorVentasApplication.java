package com.example.procesador_ventas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class ProcesadorVentasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProcesadorVentasApplication.class, args);
	}

}
