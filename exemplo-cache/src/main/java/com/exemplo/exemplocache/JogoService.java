package com.exemplo.exemplocache;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Random;

@Service
public class JogoService {
    private final JogoRepository repository;

   public JogoService(JogoRepository repository) {
       this.repository = repository;
   }

    @Cacheable(cacheNames = "jogoPorId", key = "#id")
   public Jogo buscarJogoPorId(Integer id) {
       simularLatencia();
       return repository.findById(id)
               .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
   }

   private void simularLatencia(){
       Random random = new Random();
       int atraso = random.nextInt(3, 10);
       try{
           Thread.sleep(atraso * 1000);
       } catch (InterruptedException e){
           throw new RuntimeException(e);
       }
   }

    @CacheEvict(cacheNames = "jogoPorId", key = "#id")
    public void removerPorId(int id) {
       if(!repository.existsById(id)){
           throw new ResponseStatusException(HttpStatus.NOT_FOUND);
       }
       repository.deleteById(id);
    }

    @CachePut(cacheNames = "jogoPorId", key = "#jogoParaCadastro.id")
    public Jogo cadastrar(Jogo jogoParaCadastro) {
       jogoParaCadastro.setId(null);
       return repository.save(jogoParaCadastro);
    }
}
