package com.projetos.ms_core_academico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MsCoreAcademicoApplication {
	public static void main(String[] args) {
		SpringApplication.run(MsCoreAcademicoApplication.class, args);
	}
}