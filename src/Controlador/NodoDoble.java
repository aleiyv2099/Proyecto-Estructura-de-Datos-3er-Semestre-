package Controlador;

public class NodoDoble {
    private Datos dato;
    private NodoDoble siguiente;
    private NodoDoble anterior;

    public NodoDoble(Datos dato) {
        this.dato = dato;
        siguiente = null;
        anterior = null;
    }

    public Datos getDato() {
        return dato;
    }

    public void setDato(Datos dato) {
        this.dato = dato;
    }

    public NodoDoble getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble siguiente) {
        this.siguiente = siguiente;
    }

    public NodoDoble getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble anterior) {
        this.anterior = anterior;
    }
}
