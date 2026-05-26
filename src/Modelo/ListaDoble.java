package Modelo;

import Controlador.Datos;
import Controlador.NodoDoble;
import javax.swing.JOptionPane;

public class ListaDoble {
    private NodoDoble cabecera;

    public ListaDoble() {
        cabecera = null;
    }

    public boolean esVacia() {
        return cabecera == null;
    }

    public void insertarCabecera(Datos dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (esVacia()) {
            cabecera = nuevo;
        }
    }

    public void insertarInicio(Datos dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (esVacia()) {
            cabecera = nuevo;
        } else {
            nuevo.setSiguiente(cabecera);
            cabecera.setAnterior(nuevo);
            cabecera = nuevo;
        }
    }

    public void insertarFinal(Datos dato) {
        if (esVacia()) {
            insertarCabecera(dato);
        } else {
            NodoDoble nuevo = new NodoDoble(dato);
            NodoDoble aux = cabecera;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
            nuevo.setAnterior(aux);
        }
    }

    public void insertarPosicion(Datos dato, int posicion) {
        if (posicion == 0) {
            if (cabecera == null)
                insertarCabecera(dato);
            else
                insertarInicio(dato);
        } else if (posicion >= size()) {
            insertarFinal(dato);
        } else {
            NodoDoble nuevo = new NodoDoble(dato);
            NodoDoble aux = cabecera;
            int recorrido = 1;
            while (recorrido != posicion) {
                aux = aux.getSiguiente();
                recorrido++;
            }
            nuevo.setSiguiente(aux.getSiguiente());
            aux.getSiguiente().setAnterior(nuevo);
            aux.setSiguiente(nuevo);
            nuevo.setAnterior(aux);
        }
    }

    public void eliminarInicio() {
        if (!esVacia() && cabecera.getSiguiente() != null) {
            cabecera = cabecera.getSiguiente();
            cabecera.setAnterior(null);
        }
    }

    public void eliminarFinal() {
        if (!esVacia()) {
            if (cabecera.getSiguiente() == null) {
                cabecera = null;
                return;
            }
            NodoDoble aux = cabecera;
            while (aux.getSiguiente().getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(null);
        }
    }

    public void eliminar(int posicion) {
        if (esVacia()) return;
        if (posicion == 0) {
            eliminarInicio();
        } else if (posicion == size() - 1) {
            eliminarFinal();
        } else if (posicion > 0 && posicion < size()) {
            NodoDoble aux = cabecera;
            int pos = 0;
            while (pos < posicion) {
                aux = aux.getSiguiente();
                pos++;
            }
            aux.getAnterior().setSiguiente(aux.getSiguiente());
            aux.getSiguiente().setAnterior(aux.getAnterior());
            aux.setSiguiente(null);
            aux.setAnterior(null);
        }
    }

    public int size() {
        int contador = 0;
        NodoDoble aux = cabecera;
        while (aux != null) {
            aux = aux.getSiguiente();
            contador++;
        }
        return contador;
    }

    public NodoDoble buscar(String nombre) {
        NodoDoble aux = cabecera;
        while (aux != null) {
            if (aux.getDato().getNombres().equals(nombre)) {
                return aux;
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public NodoDoble get(int posicion) {
        NodoDoble aux = cabecera;
        int contador = 0;
        while (contador != posicion) {
            aux = aux.getSiguiente();
            contador++;
        }
        return aux;
    }

    public void modificar(String ced, Datos datoModificar) {
        NodoDoble aux = buscar(ced);
        if (aux != null) {
            aux.setDato(datoModificar);
        }
    }

    public String leer() {
        String resultado = "";
        NodoDoble aux = cabecera;
        while (aux != null) {
            resultado += "[" + aux.getDato() + "]\n";
            aux = aux.getSiguiente();
        }
        return resultado;
    }

    public void eliminar(NodoDoble nodoEliminar) {
        if (nodoEliminar == null || esVacia()) return;
        NodoDoble aux = cabecera;
        while (aux != null) {
            if (aux == nodoEliminar) {
                if (aux.getAnterior() != null)
                    aux.getAnterior().setSiguiente(aux.getSiguiente());
                else
                    cabecera = aux.getSiguiente();
                if (aux.getSiguiente() != null)
                    aux.getSiguiente().setAnterior(aux.getAnterior());
                aux.setSiguiente(null);
                aux.setAnterior(null);
                return;
            }
            aux = aux.getSiguiente();
        }
    }
}
