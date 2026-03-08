package com.dev.dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * @SpringBootApplication é uma anotação que combina:
 *   - @Configuration: define a classe como fonte de beans
 *   - @EnableAutoConfiguration: habilita configuração automática do Spring
 *   - @ComponentScan: varre o pacote em busca de componentes
 */
@SpringBootApplication
public class DashboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(DashboardApplication.class, args);
        System.out.println("\n✅ Dashboard rodando em: http://localhost:8080\n");
    }
}
