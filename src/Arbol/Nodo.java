package Arbol;
public class Nodo {
    private int dato;
    private Nodo iz,dr;
    private int altura; // Nuevo atributo    
    public Nodo(int dato, Nodo izquierda, Nodo derecha){
        this.dato = dato;
        this.iz = izquierda;
        this.dr = derecha;
                this.altura = 1; // Inicializamos la altura en 1
    }
    public int getDato() {
        return dato;
    }
    public void setDato(int dato) {
        this.dato = dato;
    }
    public Nodo getIz() {
        return iz;
    }
    public void setIz(Nodo iz) {
        this.iz = iz;
    }
    public Nodo getDr() {
        return dr;
    }
    public void setDr(Nodo dr) {
        this.dr = dr;
    }
    
    //AVL
    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }
}




