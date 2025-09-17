package com.exemplo.produtornotificacaorabbitmq;


import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class NotificacaoService {
    @Autowired
    private RabbitTemplate template;

    @Autowired
    private Queue queue;

    @Scheduled(fixedDelay = 1000, initialDelay = 500)
    public void send(String mensagem) {
        this.template.convertAndSend(queue.getName(), mensagem);
        System.out.println(" [x] Enviado: " + mensagem);
    }

}
