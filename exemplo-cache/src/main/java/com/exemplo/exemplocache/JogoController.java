package com.exemplo.exemplocache;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jogos")
public class JogoController {
    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarPorId(@PathVariable int id) {
        long inicio = System.currentTimeMillis();
        Jogo jogo = service.buscarJogoPorId(id);
        long fim = System.currentTimeMillis();

        System.out.println("Demorou " + (fim - inicio) + " milisegundos");
        return ResponseEntity.ok(jogo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerPorId(@PathVariable int id) {
        service.removerPorId(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping
    public ResponseEntity<Jogo> adicionarJogo(@RequestBody Jogo jogo){
        service.cadastrar(jogo);
        return ResponseEntity.ok(jogo);
    }
}
