package com.exemplo.projeto2909;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Projeto2909Application {

    public static void main(String[] args) {
       // SpringApplication.run(Projeto2909Application.class, args);

        // GENERICS <T>
        ArrayList listaEstranha = new ArrayList<>();
        listaEstranha.add("DIEGO");
        listaEstranha.add(10);
        listaEstranha.add(false);
        listaEstranha.add(20.0);

        Optional optTexto = Optional.of("DIEGO");

        // Generics servem para criar um subtipo, o tipo aqui é MOCHILA e o subtipo é genérico, nesse exemplo passamos String
        Mochila<String> teste = new Mochila<>("teste");

        // Map tem um tipo genérico, ele recebe um tipo e transforma em outro T -> R
        // Exemplo: Estamos usando o map para transformar uma lista de strings em inteiros
        List<String> textos = new ArrayList<>();
        List<Integer> list = textos.stream()
                .map(texto -> textos.size())
                .toList();
    }

    // O tipo genérico serve para deixar os elementos flexíveis, nós queremos que a pessoa que for implementar passe o tipo

}
