package Ordenamiento;
import java.awt.Color;
public class JPanelOrdenamiento extends javax.swing.JPanel {
    public JPanelOrdenamiento() {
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

        lblArreglo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TxtAreaArrg1 = new javax.swing.JTextArea();
        iconBckground = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblArreglo.setFont(new java.awt.Font("Georgia", 0, 36)); // NOI18N
        lblArreglo.setText("¿Qué es Ordenamiento?");
        add(lblArreglo, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, 54));

        TxtAreaArrg1.setEditable(false);
        TxtAreaArrg1.setColumns(20);
        TxtAreaArrg1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        TxtAreaArrg1.setRows(5);
        TxtAreaArrg1.setText("El ordenamiento es un concepto fundamental \nen estructuras de datos y algoritmos. \nSe refiere al proceso de organizar los \nelementos de una colección (como un \narreglo o una lista) de acuerdo con un cierto \ncriterio o regla predefinida. El objetivo \nprincipal del ordenamiento es facilitar la \nbúsqueda y recuperación eficientes de datos,\n así como mejorar la legibilidad y \ncomprensión de la información almacenada.");
        TxtAreaArrg1.setWrapStyleWord(true);
        jScrollPane1.setViewportView(TxtAreaArrg1);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 66, 488, 428));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea TxtAreaArrg1;
    private javax.swing.JLabel iconBckground;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblArreglo;
    // End of variables declaration//GEN-END:variables
}
