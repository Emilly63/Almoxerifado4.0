package com.example.demo.configBD;

import com.example.demo.repository.InstrutoresRepository;

import com.example.demo.entidade.Instrutores;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;



@Configuration
public class DataSeeder {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner initDatabase(InstrutoresRepository instrutoresRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (instrutoresRepository.count() == 0) {
            
                Instrutores emilly = new Instrutores("Emilly", 113000, "(31)9999-0000", "emi123@gmail.com", passwordEncoder.encode("emi1234"));
                instrutoresRepository.save(emilly);

                System.out.println("Instrutores de teste criados com sucesso!");
            }
        };
    }
} 