package com.exemplo.produtornotificacaorabbitmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
public class ProdutorNotificacaoRabbitMqApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProdutorNotificacaoRabbitMqApplication.class, args);
    }

}
