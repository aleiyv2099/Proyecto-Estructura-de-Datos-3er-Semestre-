
package Listas.ListasCirculares;
import Listas.*;
import Arreglos.*;
import java.awt.BorderLayout;
import java.awt.Desktop;
import java.net.URI;
public class JPanelListasCircularesAlg extends javax.swing.JPanel {
    public JPanelListasCircularesAlg() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnPEOrdena = new javax.swing.JButton();
        lblTitulo1 = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion1 = new javax.swing.JLabel();
        lblDescripcion2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPEOrdena.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        btnPEOrdena.setText("Algoritmos");
        btnPEOrdena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEOrdenaActionPerformed(evt);
            }
        });
        add(btnPEOrdena, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 280, 80));

        lblTitulo1.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        lblTitulo1.setText("Algoritmos");
        add(lblTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, 50));

        lblTitulo.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        lblTitulo.setText("Listas Simples");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, 50));

        lblDescripcion1.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion1.setText("El siguiente botón");
        add(lblDescripcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, -1));

        lblDescripcion2.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion2.setText("se encuentra pulsando este botón");
        add(lblDescripcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnPEOrdenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEOrdenaActionPerformed
        try{
            if(Desktop.isDesktopSupported()){
                Desktop desktop = Desktop.getDesktop();
                if(desktop.isSupported(Desktop.Action.BROWSE)){
                    desktop.browse(new URI("https://ugye-my.sharepoint.com/:b:/g/personal/alex_quimizpla_ug_edu_ec/EU8xmTtnzGZOpKEAJc-BMYoBFHf4ZyoTDJ_MwY9qArd9Xg?e=0t5mdk"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnPEOrdenaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPEOrdena;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblDescripcion1;
    private javax.swing.JLabel lblDescripcion2;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo1;
    // End of variables declaration//GEN-END:variables
}
