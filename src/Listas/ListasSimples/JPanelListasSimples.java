
package Listas.ListasSimples;
import Listas.*;
import Arreglos.*;
import java.awt.Color;
public class JPanelListasSimples extends javax.swing.JPanel {
    public JPanelListasSimples() {
        initComponents();
        
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setBorder(null);
        jScrollPane1.setViewportBorder(null);
        
        TxtAreaArrg1.setBorder(null);
        TxtAreaArrg1.setBackground(new Color(0,0,0,0));
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        TxtAreaArrg1 = new javax.swing.JTextArea();
        lblArreglo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TxtAreaArrg1.setEditable(false);
        TxtAreaArrg1.setColumns(20);
        TxtAreaArrg1.setFont(new java.awt.Font("Montserrat", 0, 24)); // NOI18N
        TxtAreaArrg1.setRows(5);
        TxtAreaArrg1.setText("Una lista simplemente enlazada es una\ncolección lineal de elementos llamados\nnodos. El orden entre ellos se establece\nmediante punteros; direcciones o\nreferencias a otros nodos. tipo de los datos\nque se quiera almacenar en la lista.\nSon secuencias de nodos, los que se\nguardan campos de datos arbitrarios y una\no dos referencias, enlaces o punteros al\nnodo anterior o posterior");
        jScrollPane1.setViewportView(TxtAreaArrg1);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 480, 400));

        lblArreglo.setFont(new java.awt.Font("Georgia", 0, 36)); // NOI18N
        lblArreglo.setText("¿Qué son Listas Simples?");
        add(lblArreglo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea TxtAreaArrg1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblArreglo;
    // End of variables declaration//GEN-END:variables
}
