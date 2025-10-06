package com.turmab.helpdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal que inicializa a aplicação Spring Boot para o sistema Help Desk.
 * <p>
 * A anotação {@code @SpringBootApplication} é uma conveniência que engloba as
 * anotações {@code @Configuration}, {@code @EnableAutoConfiguration} e
 * {@code @ComponentScan}, habilitando as funcionalidades essenciais do Spring Boot.
 *
 * @author Seu Nome (ou nome do time de desenvolvimento)
 * @version 1.0
 * @since 2025-10-06
 */
@SpringBootApplication
public class HelpdeskturmabApplication {

	/**
	 * Ponto de entrada (entry point) para a execução da aplicação Spring.
	 * <p>
	 * Este método utiliza a classe {@code SpringApplication} para iniciar o
	 * contêiner do Spring, que por sua vez configura e executa a aplicação.
	 *
	 * @param args Argumentos da linha de comando (não utilizados neste projeto).
	 */
	public static void main(String[] args) {
		SpringApplication.run(HelpdeskturmabApplication.class, args);
	}

}