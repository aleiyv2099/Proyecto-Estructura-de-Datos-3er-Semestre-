package Modelo;

import Controlador.Datos;
import Controlador.Nodo;
import javax.swing.JOptionPane;

public class ListaCircular {
    private Nodo cabecera;

    public ListaCircular() {
        this.cabecera = null;
    }

    public boolean esVacia() {
        return cabecera == null;
    }

    public void insertarElementos(Datos dato) {
        Nodo nuevo = new Nodo(dato);
        if (esVacia()) {
            cabecera = nuevo;
            cabecera.setSiguiente(cabecera);
        } else {
            nuevo.setSiguiente(cabecera.getSiguiente());
            cabecera.setSiguiente(nuevo);
        }
    }

    public void eliminar(String dato) {
        if (esVacia()) return;
        if (cabecera.getSiguiente() == cabecera && cabecera.getDato().getNombres().equals(dato)) {
            cabecera.setSiguiente(null);
            cabecera = null;
            return;
        }
        if (cabecera.getDato().getNombres().equals(dato)) {
            eliminarcabecera();
            return;
        }
        Nodo aux = cabecera;
        while (aux.getSiguiente() != cabecera) {
            if (aux.getSiguiente().getDato().getNombres().equals(dato)) {
                Nodo eliminar = aux.getSiguiente();
                aux.setSiguiente(eliminar.getSiguiente());
                eliminar.setSiguiente(null);
                return;
            }
            aux = aux.getSiguiente();
        }
    }

    public void eliminarcabecera() {
        if (!esVacia()) {
            if (cabecera.getSiguiente() == cabecera) {
                cabecera.setSiguiente(null);
                cabecera = null;
            } else {
                Nodo aux = cabecera;
                while (aux.getSiguiente() != cabecera) {
                    aux = aux.getSiguiente();
                }
                cabecera = cabecera.getSiguiente();
                aux.setSiguiente(cabecera);
            }
        }
    }

    public String presentar() {
        String texto = "";
        if (!esVacia()) {
            Nodo aux = cabecera;
            texto = aux.getDato() + "\n";
            while (aux.getSiguiente() != cabecera) {
                aux = aux.getSiguiente();
                texto += aux.getDato() + "\n";
            }
        }
        return texto;
    }

    public void buscar(String nombre) {
        if (!esVacia()) {
            Nodo aux = cabecera;
            if (aux.getDato().getNombres().equals(nombre)) {
                JOptionPane.showMessageDialog(null, "Los datos del elemento encontrado son: " + aux.getDato().getNombres());
                return;
            }
            while (aux.getSiguiente() != cabecera) {
                if (aux.getSiguiente().getDato().getNombres().equals(nombre)) {
                    JOptionPane.showMessageDialog(null, "Los datos del elemento encontrado son: " + aux.getSiguiente().getDato().getNombres());
                    return;
                }
                aux = aux.getSiguiente();
            }
        }
    }

    public void eliminarLista() {
        if (!esVacia()) {
            cabecera.setSiguiente(null);
            cabecera = null;
        }
    }

    public void modificar(String nombre, String nuevonombre) {
        if (!esVacia()) {
            Nodo aux = cabecera;
            if (aux.getDato().getNombres().equals(nombre)) {
                aux.getDato().setNombres(nuevonombre);
                return;
            }
            aux = aux.getSiguiente();
            while (aux != cabecera) {
                if (aux.getDato().getNombres().equals(nombre)) {
                    aux.getDato().setNombres(nuevonombre);
                    return;
                }
                aux = aux.getSiguiente();
            }
        }
    }

    public int size() {
        if (esVacia()) return 0;
        Nodo aux = cabecera;
        int cont = 1;
        while (aux.getSiguiente() != cabecera) {
            cont++;
            aux = aux.getSiguiente();
        }
        return cont;
    }

    public Nodo get(int posicion) {
        Nodo aux = cabecera;
        int contador = 0;
        while (contador != posicion) {
            aux = aux.getSiguiente();
            contador++;
        }
        return aux;
    }
}
