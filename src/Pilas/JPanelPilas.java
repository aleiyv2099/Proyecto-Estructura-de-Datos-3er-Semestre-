
package Pilas;
import Listas.ListasSimples.*;
import Listas.*;
import Arreglos.*;
import java.awt.Color;
public class JPanelPilas extends javax.swing.JPanel {
    public JPanelPilas() {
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
        TxtAreaArrg1.setText("Es una lista ordenada o estructura de\ndatos que permite almacenar y recuperar\ndatos, siendo el modo de acceso a sus\nelementos de tipo LIFO (del inglés Last In\nFirst Out, \"último en entrar, primero \nen salir\").\nSolamente tiene una puerta de acceso por \nla que se insertan y eliminan los datos.");
        jScrollPane1.setViewportView(TxtAreaArrg1);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 480, 400));

        lblArreglo.setFont(new java.awt.Font("Georgia", 0, 36)); // NOI18N
        lblArreglo.setText("¿Qué son Pilas?");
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
