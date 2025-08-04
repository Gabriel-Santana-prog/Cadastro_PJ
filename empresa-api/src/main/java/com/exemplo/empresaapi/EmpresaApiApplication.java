package com.exemplo.empresaapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class EmpresaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpresaApiApplication.class, args);
        System.out.println(" API de Empresas iniciada com sucesso!");
        System.out.println(" Acesse: http://localhost:8080");
    }
}

