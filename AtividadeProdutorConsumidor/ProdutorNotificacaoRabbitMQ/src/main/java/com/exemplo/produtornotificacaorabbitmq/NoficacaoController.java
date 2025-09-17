package com.exemplo.produtornotificacaorabbitmq;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notificacao")
public class NoficacaoController {
    @Autowired
    private NotificacaoService notificacaoService;

    @PostMapping("/enviar")
    public ResponseEntity<?> Enviar(
            @RequestBody NotificacaoDTO notificacao
    ){
        try {
            notificacaoService.send(notificacao.mensagem());
            return ResponseEntity.status(200)
                    .body("Mensagem enviada com sucesso: " + notificacao.mensagem());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Erro ao enviar notificação");
        }
    }
}
