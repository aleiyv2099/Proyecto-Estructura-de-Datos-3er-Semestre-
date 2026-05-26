package Arbol;
import java.util.LinkedList;
import javax.swing.JPanel;
public class ImplementacionArbol {
    BaseArbol arbols = new BaseArbol();
    public ImplementacionArbol() {  }
    public boolean insert(Integer dato) {
        return (this.arbols.aggInfo(dato)); }
    public String preOrden() {
        LinkedList it = this.arbols.preOrden();
        return (recorrer(it, "Recorrido PreOrden")); }
    public String inOrden() {
        LinkedList it = this.arbols.inOrden();
        return (recorrer(it, "Recorrido InOrden"));
    }
    public String postOrden() {
        LinkedList it = this.arbols.postOrden();
        return (recorrer(it, "Recorrido PosOrden"));
    }
    private String recorrer(LinkedList lin, String a) {
        int i = 0;
        String r = a + "\n";
        while (i < lin.size()) {
            r += "\t" + lin.get(i).toString() + "";
            i++;
        }
        return (r);
    }
    public String buscar(Integer dato) {
        boolean siEsta = this.arbols.verificar(dato);
        String r = "El dato:" + dato.toString() + "\n";
        r += siEsta ? "Si se encuentra en el arbol" : "No se encuentra en el arbol";
        return (r);
    }
    public boolean eliminarNodo(Integer dato) {
    boolean eliminado = this.arbols.eliminar(dato);
    if (eliminado) {
        return true;
    } else {
        return false;
        }
    }
    public boolean actualizarNodo(int datoAntiguo, int datoNuevo) {
    if (eliminarNodo(datoAntiguo)) {
        return insert(datoNuevo);
    }
    return false;
}
        public int obtenerAltura() {
        return this.arbols.getAlta();
    }
    
      public int obtenerLCI() {
        return this.arbols.calcularLCI();
    }
    
        public int obtenerLCE() {
        return this.arbols.calcularLCE();
    }  
      
    public JPanel getDibujo() {
        return this.arbols.getDibujarA();
    }
    public void ordenarAVL() {
        this.arbols.ordenarAVL();
    }
}