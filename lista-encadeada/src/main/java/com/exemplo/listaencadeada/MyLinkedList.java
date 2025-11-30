package com.exemplo.listaencadeada;

public class MyLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int tamanho;

    public void add(E elemento){
        Node<E> novo = new Node<>(elemento);

        if(tamanho == 0){
            head = novo;
        } else{
            tail.setNext(novo);
        }

        tail = novo;
        tamanho++;
    }

    public void exibe(){
        int contador = 0;
        Node<E> atual = head;
        while(contador < tamanho){
            System.out.println(atual.getValue());
            atual = atual.getNext();
            contador++;
        }
    }


    public E get(int index){
        if(index < 0 || index >= tamanho){
            throw new IllegalArgumentException("Indice não é válido");
        }

        Node<E> atual = head;

        for(int i = 0; i < index; i++){
            atual = atual.getNext();
        }

        //System.out.println(atual.getValue());
        return atual.getValue();
    }

    public void add(int index, E elemento){
        Node<E> anterior = head;
        Node<E> posterior = head;
        Node<E> novo = new Node<>(elemento);

        for(int i = 0; i < index - 1; i++){
            anterior = anterior.getNext();
        }

        for(int i = 0; i < index + 1; i++){
            posterior = posterior.getNext();
        }

        anterior.setNext(novo);
        novo.setNext(posterior);

        tamanho++;
    }

    public void remove(int index){
        Node<E> anterior = head;
        Node<E> posterior = head;

        for(int i = 0; i < index - 1; i++){
            anterior = anterior.getNext();
        }

        for(int i = 0; i < index + 1; i++){
            posterior = posterior.getNext();
        }

        anterior.setNext(posterior);
        tamanho--;
    }

}
