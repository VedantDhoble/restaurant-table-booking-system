package com.unicusine.bookingsystem.config;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfig {
    
    @Bean
    CommandLineRunner checkDatabaseConnection(DataSource dataSource){
        return args -> {
            try(Connection connection = dataSource.getConnection()){
                System.out.println("Database Connected Successfully!");
                System.out.println("Database: "+connection.getCatalog() );
                System.out.println("URL: "+connection.getMetaData().getURL());
            }catch(Exception e){
                System.err.println("Failed to connect to database: "+e.getMessage());
            }
        };
    }

}
