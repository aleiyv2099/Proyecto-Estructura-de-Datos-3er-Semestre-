package Arbol;
import java.util.LinkedList;
import javax.swing.JPanel;
public class BaseArbol {
    private Nodo raiz;
    int Nndos;
    int alta;
    public BaseArbol() {
        raiz = null;
    }
    
    //Obtener Informacion
    public boolean aggInfo(int dato) {
        Nodo Ndonuevo = new Nodo(dato, null, null);
        insertarD(Ndonuevo, raiz);
        return true;
    }
    //Insertar Nodo
    public void insertarD(Nodo Ndonuevo, Nodo pivote) {
        if (raiz == null) {
            raiz = Ndonuevo;
        } else {
            if (Ndonuevo.getDato() <= pivote.getDato()) {
                if (pivote.getIz() == null) {
                    pivote.setIz(Ndonuevo);
                } else {
                    insertarD(Ndonuevo, pivote.getIz());
                }
            } else {
                if (pivote.getDr() == null) {
                    pivote.setDr(Ndonuevo);
                } else {
                    insertarD(Ndonuevo, pivote.getDr());
                }
            }
        }
    }
    
    //Raiz
    public Nodo getRaiz() {
        return raiz;
    }
    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }
    
    //PREORDEN
    public void preorden(Nodo aux, LinkedList recorrido) {
        if (aux != null) {
            recorrido.add(aux.getDato());
            preorden(aux.getIz(), recorrido);
            preorden(aux.getDr(), recorrido);
        }
    }
    public LinkedList preOrden() {
        LinkedList rrun = new LinkedList();
        preorden(raiz, rrun);
        return rrun;
    }
    //INORDEN
    public void inorden(Nodo aux, LinkedList recorrido) {
        if (aux != null) {
            inorden(aux.getIz(), recorrido);
            recorrido.add(aux.getDato());
            inorden(aux.getDr(), recorrido);
        }
    }
    public LinkedList inOrden() {
        LinkedList rrun = new LinkedList();
        inorden(raiz, rrun);
        return rrun;
    }
    //POSTORDEN
    public void postorden(Nodo aux, LinkedList recorrido) {
        if (aux != null) {
            postorden(aux.getIz(), recorrido);
            postorden(aux.getDr(), recorrido);
            recorrido.add(aux.getDato());
        }
    }
    public LinkedList postOrden() {
        LinkedList rrun = new LinkedList();
        postorden(raiz, rrun);
        return rrun;
    }
    public boolean verificar(int dato) {
        Nodo aux = raiz;
        while (aux != null) {
            if (dato == aux.getDato()) {
                return true;
            } else if (dato > aux.getDato()) {
                aux = aux.getDr();
            } else {
                aux = aux.getIz();
            }
        }
        return false;
    }
    
    //Altura Arbol
    private void altitud(Nodo aux, int nivel) {
        if (aux != null) {
            altitud(aux.getIz(), nivel + 1);
            alta = Math.max(alta, nivel); // Considera la raíz como nivel 1
            altitud(aux.getDr(), nivel + 1);
        }
    }
    public int getAlta() {
        altitud(raiz, 1);
        return alta;
    }
    
    //Dibujar
    public JPanel getDibujarA() {
        return new GraficoArbol(this);
    }
    
    //Eliminar
    public boolean eliminar(int dato) {
        Nodo padre = null;
        Nodo actual = raiz;
        boolean esHijoIzquierdo = true;

        while (actual != null && actual.getDato() != dato) {
            padre = actual;

            if (dato < actual.getDato()) {
                actual = actual.getIz();
                esHijoIzquierdo = true;
            } else {
                actual = actual.getDr();
                esHijoIzquierdo = false;
            }
        }

        // Add a null check for actual before accessing its data
        if (actual != null) {
            // Caso 1: Nodo sin hijos
            if (actual.getIz() == null && actual.getDr() == null) {
                if (actual == raiz) {
                    raiz = null; // El árbol estaba compuesto por un solo nodo
                } else if (esHijoIzquierdo) {
                    padre.setIz(null);
                } else {
                    padre.setDr(null);
                }
            }
            // Caso 2: Nodo con un hijo
            else if (actual.getDr() == null) {
                if (actual == raiz) {
                    raiz = actual.getIz();
                } else if (esHijoIzquierdo) {
                    padre.setIz(actual.getIz());
                } else {
                    padre.setDr(actual.getIz());
                }
            } else if (actual.getIz() == null) {
                if (actual == raiz) {
                    raiz = actual.getDr();
                } else if (esHijoIzquierdo) {
                    padre.setIz(actual.getDr());
                } else {
                    padre.setDr(actual.getDr());
                }
            }
            // Caso 3: Nodo con dos hijos
            else {
                Nodo sucesor = obtenerNodoSucesor(actual);
                if (actual == raiz) {
                    raiz = sucesor;
                } else if (esHijoIzquierdo) {
                    padre.setIz(sucesor);
                } else {
                    padre.setDr(sucesor);
                }
                sucesor.setIz(actual.getIz());
            }

            return true; // Nodo eliminado con éxito
        } else {
            return false; // No se encontró el nodo a eliminar
        }
    }

    private Nodo obtenerNodoSucesor(Nodo nodo) {
        Nodo sucesorPadre = nodo;
        Nodo sucesor = nodo;
        Nodo actual = nodo.getDr();

        while (actual != null) {
            sucesorPadre = sucesor;
            sucesor = actual;
            actual = actual.getIz();
        }

        if (sucesor != nodo.getDr()) {
            sucesorPadre.setIz(sucesor.getDr());
            sucesor.setDr(nodo.getDr());
        }

        return sucesor;
    }
    public boolean actualizarNodo(int datoAntiguo, int datoNuevo) {
        // Primero, eliminamos el nodo con el dato antiguo
        if (eliminar(datoAntiguo)) {
            // Luego, insertamos el nuevo dato
            return aggInfo(datoNuevo);
        }
        return false; // Retorna false si no se pudo eliminar el nodo antiguo
    }
    
    //Longitud Camino Interno
        public int calcularLCI() {
        return calcularLCI(raiz, 1);
    }

    private int calcularLCI(Nodo nodo, int alturaPadre) {
        if (nodo == null) {
            return 0;
        }

        int alturaIzquierda = calcularLCI(nodo.getIz(), alturaPadre + 1);
        int alturaDerecha = calcularLCI(nodo.getDr(), alturaPadre + 1);

        return alturaPadre + alturaIzquierda + alturaDerecha;
    }
    
    //Longitud de Camino Externo
    public int calcularLCE() {
        return calcularLCE(raiz, 1);
    }

    private int calcularLCE(Nodo nodo, int nivel) {
        if (nodo == null) {
            return 0;
        }

        int lceIzquierda = calcularLCE(nodo.getIz(), nivel + 1);
        int lceDerecha = calcularLCE(nodo.getDr(), nivel + 1);

        int nodosEspeciales = contarNodosEspeciales(nodo);
        int lceActual = nodosEspeciales * nivel;

        return lceIzquierda + lceDerecha + lceActual;
    }
    
    private int contarNodosEspeciales(Nodo nodo) {
        if (nodo == null) {
            return 0; // Contar el nodo actual como especial
        }

        int grado = 0;
        if (nodo.getIz() != null) {
            grado += contarNodosEspeciales(nodo.getIz());
        } else {
            grado++;
        }

        if (nodo.getDr() != null) {
            grado += contarNodosEspeciales(nodo.getDr());
        } else {
            grado++;
        }

        return grado;
    }
    
   //Declaraciones para AVL

    public int altura(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return Math.max(altura(nodo.getIz()), altura(nodo.getDr())) + 1;
    }

    public int factorEquilibrio(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return altura(nodo.getIz()) - altura(nodo.getDr());
    }

    // Rotaciones AVL

    private Nodo rotacionDerecha(Nodo y) {
        Nodo x = y.getIz();
        Nodo T2 = x.getDr();

        x.setDr(y);
        y.setIz(T2);

        return x;
    }

    private Nodo rotacionIzquierda(Nodo x) {
        Nodo y = x.getDr();
        Nodo T2 = y.getIz();

        y.setIz(x);
        x.setDr(T2);

        return y;
    }

    private Nodo rotacionDobleDerecha(Nodo z) {
        z.setIz(rotacionIzquierda(z.getIz()));
        return rotacionDerecha(z);
    }

    private Nodo rotacionDobleIzquierda(Nodo z) {
        z.setDr(rotacionDerecha(z.getDr()));
        return rotacionIzquierda(z);
    }

    // OrdenarAVL

    // Método para ordenar el árbol AVL
    public void ordenarAVL() {
        raiz = ordenarAVL(raiz);
    }

    // Método recursivo para reorganizar el árbol AVL
    private Nodo ordenarAVL(Nodo nodo) {
        if (nodo == null) {
            return null;
        }

        // Recursivamente reorganizar subárboles izquierdo y derecho
        nodo.setIz(ordenarAVL(nodo.getIz()));
        nodo.setDr(ordenarAVL(nodo.getDr()));

        // Actualizar la altura de este nodo
        int alturaNodo = Math.max(altura(nodo.getIz()), altura(nodo.getDr())) + 1;
        nodo.setAltura(alturaNodo);

        // Obtener el factor de equilibrio y realizar las rotaciones si es necesario
        int factorEquilibrio = factorEquilibrio(nodo);

        // Casos de desequilibrio y rotaciones
        if (factorEquilibrio > 1) {
            if (factorEquilibrio(nodo.getIz()) >= 0) {
                // Rotación Simple Derecha
                return rotacionDerecha(nodo);
            } else {
                // Rotación Doble Derecha
                return rotacionDobleDerecha(nodo);
            }
        } else if (factorEquilibrio < -1) {
            if (factorEquilibrio(nodo.getDr()) <= 0) {
                // Rotación Simple Izquierda
                return rotacionIzquierda(nodo);
            } else {
                // Rotación Doble Izquierda
                return rotacionDobleIzquierda(nodo);
            }
        }

        return nodo;
    }
}