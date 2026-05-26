package Colas;

import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private Queue<Integer> q;
    private int capacidad;

    public Cola(int capacidad) {
        this.capacidad = capacidad;
        this.q = new LinkedList<>();
    }

    public boolean estaVacia() {
        return q.isEmpty();
    }

    public boolean estaLlena() {
        return q.size() >= capacidad;
    }

    public void encolarElemento(int elemento) {
        if (!estaLlena()) {
            q.offer(elemento);
        }
    }

    public void desencolarElemento() {
        if (!estaVacia()) {
            q.poll();
        }
    }

    public Integer[] getElementos() {
        return q.toArray(new Integer[0]);
    }
}
