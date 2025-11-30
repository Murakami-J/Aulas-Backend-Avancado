package com.exemplo.projeto2909;

public class Mochila<T> { // Aqui pode ser qualquer nome: Batata, Banana, seria um tipo genérico, não importa se é String, double, int.
    // Quem vai passar o tipo aqui é quem vai criar/instânciar o objeto
    private T elemento;

    public Mochila(T elemento) {
        this.elemento = elemento;
    }

    public T getElemento() {
        return elemento;
    }

    public void setElemento(T elemento) {
        this.elemento = elemento;
    }
}
