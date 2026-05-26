
package Listas.ListasCirculares;
import Listas.*;
import Arreglos.*;
import java.awt.Desktop;
import java.net.URI;
public class JPanelPEListasCirculares extends javax.swing.JPanel {
    public JPanelPEListasCirculares() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDescripcion2 = new javax.swing.JLabel();
        btnPEArray = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion1 = new javax.swing.JLabel();
        iconBckground = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDescripcion2.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion2.setText("se encuentra pulsando este botón");
        add(lblDescripcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        btnPEArray.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        btnPEArray.setText("Prueba de escritorio");
        btnPEArray.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEArrayActionPerformed(evt);
            }
        });
        add(btnPEArray, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 280, 80));

        lblTitulo.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        lblTitulo.setText("Prueba de escritorio de arreglo");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 390, 50));

        lblDescripcion1.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion1.setText("La siguiente prueba de escritorio ");
        add(lblDescripcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnPEArrayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEArrayActionPerformed
     try{
        if(Desktop.isDesktopSupported()){
                Desktop desktop = Desktop.getDesktop();
                if(desktop.isSupported(Desktop.Action.BROWSE))
                    desktop.browse(new URI("https://1drv.ms/x/c/c5d6d2dc67c1a002/EQwDw84NKzZOmJOuXLVw6tgBIx79jR0tNdzbCEtmMSkChA?e=lguYaD"));
        }
               
                } catch (Exception e) {
                    e.printStackTrace();
                }
    }//GEN-LAST:event_btnPEArrayActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPEArray;
    private javax.swing.JLabel iconBckground;
    private javax.swing.JLabel lblDescripcion1;
    private javax.swing.JLabel lblDescripcion2;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
