package config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import services.DBService;

@Configuration
public class DevConfig {

    @Autowired
    private DBService dbService;

    @Bean
    public boolean instanciaDB() {
        dbService.instanciaDB();
        return true;
    }
}