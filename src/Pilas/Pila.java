package Pilas;

import java.util.Stack;

public class Pila {
    private Stack<Integer> stack;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.stack = new Stack<>();
    }

    public boolean estaVacia() {
        return stack.isEmpty();
    }

    public boolean estaLlena() {
        return stack.size() >= capacidad;
    }

    public void insertarElemento(int elemento) {
        if (!estaLlena()) {
            stack.push(elemento);
        }
    }

    public void eliminarElemento() {
        if (!estaVacia()) {
            stack.pop();
        }
    }

    public Integer[] getElementos() {
        return stack.toArray(new Integer[0]);
    }
}
