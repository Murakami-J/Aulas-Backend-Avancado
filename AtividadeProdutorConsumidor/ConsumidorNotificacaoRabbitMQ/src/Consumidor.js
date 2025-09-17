#!/usr/bin/env node

var amqp = require('amqplib/callback_api');
const axios = require('axios');

amqp.connect('amqp://myuser:secret@localhost', function(error0, connection) {
    if (error0) {
        throw error0;
    }
    connection.createChannel(function(error1, channel) {
        if (error1) {
            throw error1;
        }

        var queue = 'notification.queue';

        channel.assertQueue(queue, {
            durable: true
        });

        console.log(" [*] Waiting for messages in %s. To exit press CTRL+C", queue);

        channel.consume(queue, function(msg) {
            const mensagem = msg.content.toString();
            console.log(" [x] Received %s", msg.content.toString());

            axios.post('http://localhost:3000/mensagens', {
                    mensagem: mensagem,
                    dataInclusao: new Date().toISOString()
                });
        }, {
            noAck: true
        });
    });
});