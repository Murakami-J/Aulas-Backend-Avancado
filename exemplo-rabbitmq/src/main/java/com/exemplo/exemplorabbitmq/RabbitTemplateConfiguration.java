package com.exemplo.exemplorabbitmq;


import lombok.RequiredArgsConstructor;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RabbitTemplateConfiguration {
    //Mappear o ambiente RabbitMQ

    // Injeção de Dependência para fazer a conexão com o rabbitmq
    private final ConnectionFactory connectionFactory;

    // O Value é o valor que está no application properties, não é exclusivo do rabbitmq, é algo do spring
    @Value("${broker.exchange.name}")
    private String exchangeName;

    @Value("${broker.queue.name}")
    private String queueName;

    @Value("${broker.routing.key.name.message}")
    private String routingKeyNameMessage;

    @Value("${broker.routing.key.name.bind}")
    private String routingKeyNameBind;

    // Aqui é o nome da exchange, no caso estamos utilziando a TOPIC
    // Definir qual o tipo da exchange que vamos conectar
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    // O nome da exchange não pode ser igual
    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange("nome");
    }

    // Fila: colocamos que é durável, ou seja, se a mensagem não chegar, ele continua armazenando
    @Bean
    public Queue queue() {
        return new Queue(queueName, true);
    }

    // É preciso criar um binding, queue, rabbitTemplate para cada exchange criada
    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with(routingKeyNameBind);
    }

    @Bean
    public RabbitTemplate rabbitTemplate() {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setExchange(exchangeName);
        rabbitTemplate.setRoutingKey(routingKeyNameMessage);
        rabbitTemplate.setMessageConverter(new Jackson2JsonMessageConverter());
        return rabbitTemplate;
    }
}
