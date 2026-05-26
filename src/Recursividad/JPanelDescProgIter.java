package Recursividad;
import java.awt.Color;
public class JPanelDescProgIter extends javax.swing.JPanel {
    public JPanelDescProgIter() {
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
        lblArreglo.setText("Descripción del programa");
        add(lblArreglo, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, 54));

        TxtAreaArrg1.setEditable(false);
        TxtAreaArrg1.setColumns(20);
        TxtAreaArrg1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        TxtAreaArrg1.setRows(5);
        TxtAreaArrg1.setText("En este programa, el arreglo que fue\ningresado por el usuario de primera mano\nmás los elementos que también fueron\ningresados, mediante un botón va a\npermitir ordenar los elementos que fueron\nproporcionados, pero no de manera\nmetódica, sino de manera iterativa.");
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
