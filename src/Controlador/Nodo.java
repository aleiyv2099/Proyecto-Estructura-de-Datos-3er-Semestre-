package Controlador;

public class Nodo {
    private Datos dato;
    private Nodo siguiente;
    private int clave;

    public Nodo(Datos dato) {
        this.dato = dato;
        siguiente = null;
    }

    public Nodo(Datos dato, int clave) {
        this.dato = dato;
        this.clave = clave;
        siguiente = null;
    }

    public Datos getDato() {
        return dato;
    }

    public void setDato(Datos dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }
}
