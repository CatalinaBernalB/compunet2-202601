package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.repository.GameRepository;
import com.example.service.GameService;

@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {

    @Bean(initMethod = "init", destroyMethod = "destroy")
    public GameRepository gameRepository() {
        return new GameRepository();
    }

    // Inyección de dependencias por archivo config con constructor
   /*  @Bean
    public GameService gameService(GameRepository gameRepository) {
        return new GameService(gameRepository);
    }*/
}
