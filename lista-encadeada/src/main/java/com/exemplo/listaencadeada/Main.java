package com.exemplo.listaencadeada;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.LinkedList;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        /*LinkedList<String> teste = new LinkedList<>();
        teste.add("Diego");
        teste.add("Lucas");
        System.out.println(teste.getFirst());
        System.out.println(teste.getLast());*/

        MyLinkedList<Integer> lista = new MyLinkedList();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        lista.add(4);
        lista.add(5);

        //lista.remove(1);
        //lista.get(3);
        lista.add(1, 15);
        lista.exibe();
    }

}
