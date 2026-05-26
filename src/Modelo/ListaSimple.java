package Modelo;

import Controlador.Datos;
import Controlador.Nodo;
import javax.swing.JOptionPane;

public class ListaSimple {
    private Nodo nodo;

    public ListaSimple() {
        this.nodo = null;
    }

    public boolean esVacia() {
        return nodo == null;
    }

    public void insertar(Datos dato) {
        Nodo nuevo = new Nodo(dato);
        if (esVacia()) {
            nodo = nuevo;
        } else {
            Nodo aux = nodo;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void insertaInicio(Datos dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(nodo);
        nodo = nuevo;
    }

    public void eliminarlista() {
        if (!esVacia()) {
            nodo.setSiguiente(null);
            nodo = null;
        }
    }

    public String presentar() {
        String texto = "";
        Nodo aux = nodo;
        while (aux != null) {
            texto += aux.getDato() + "\n";
            aux = aux.getSiguiente();
        }
        return texto;
    }

    public void eliminarInicio() {
        if (!esVacia()) {
            nodo = nodo.getSiguiente();
        }
    }

    public void insertaFin(Datos dato) {
        Nodo nuevo = new Nodo(dato);
        if (esVacia()) {
            nodo = nuevo;
        } else {
            Nodo aux = nodo;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void eliminaFin() {
        if (!esVacia()) {
            if (nodo.getSiguiente() == null) {
                nodo = null;
                return;
            }
            Nodo aux = nodo;
            while (aux.getSiguiente().getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(null);
        }
    }

    public int size() {
        Nodo aux = nodo;
        int cont = 0;
        while (aux != null) {
            cont++;
            aux = aux.getSiguiente();
        }
        return cont;
    }

    public void insertaEntreNodos(Datos dato, int pos) {
        if (pos == 0) {
            insertaInicio(dato);
            return;
        }
        if (pos >= size()) {
            insertaFin(dato);
            return;
        }
        Nodo nuevo = new Nodo(dato);
        Nodo aux = nodo;
        Nodo prev = null;
        int recorrido = 0;
        while (recorrido != pos) {
            prev = aux;
            aux = aux.getSiguiente();
            recorrido++;
        }
        nuevo.setSiguiente(aux);
        prev.setSiguiente(nuevo);
    }

    public void eliminarEntreNodos(int pos) {
        if (esVacia()) return;
        if (pos == 0) {
            eliminarInicio();
            return;
        }
        if (pos >= size() - 1) {
            eliminaFin();
            return;
        }
        Nodo aux = nodo;
        Nodo prev = null;
        int recorrido = 0;
        while (recorrido != pos) {
            prev = aux;
            aux = aux.getSiguiente();
            recorrido++;
        }
        prev.setSiguiente(aux.getSiguiente());
    }

    public void buscar(int pos) {
        if (!esVacia()) {
            Nodo aux = nodo;
            int recorrido = 0;
            while (recorrido < pos && aux != null) {
                aux = aux.getSiguiente();
                recorrido++;
            }
            if (aux != null) {
                JOptionPane.showMessageDialog(null, "EL VALOR DE LA POSICION " + pos + " ES: " + aux.getDato());
            }
        }
    }

    public Nodo buscarNodoIndice(int indice) {
        Nodo aux = nodo;
        int tamano = 0;
        while (aux != null) {
            if (tamano == indice)
                return aux;
            aux = aux.getSiguiente();
            tamano++;
        }
        return null;
    }

    public Nodo get(int posicion) {
        Nodo aux = nodo;
        int contador = 0;
        while (contador != posicion) {
            aux = aux.getSiguiente();
            contador++;
        }
        return aux;
    }

    public void modificar(int pos, Datos nuevodato) {
        if (!esVacia()) {
            Nodo aux = nodo;
            int recorrido = 0;
            while (recorrido != pos) {
                aux = aux.getSiguiente();
                recorrido++;
            }
            aux.setDato(nuevodato);
        }
    }
}
