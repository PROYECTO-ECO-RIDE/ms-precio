package com.ecoride.ms_precio.config;

import com.ecoride.ms_precio.model.Precio;
import com.ecoride.ms_precio.repository.PrecioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(PrecioRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Precio(null, "SCOOTER", 500.0, 100.0));
                repository.save(new Precio(null, "BICICLETA", 300.0, 50.0));
                repository.save(new Precio(null, "AUTO", 1000.0, 250.0));
                System.out.println("Configuraciones de Precio inicializadas.");
            }
        };
    }
}