package Busqueda;
import java.awt.Desktop;
import java.net.URI;
public class JPanelPEBusqueda extends javax.swing.JPanel {
    public JPanelPEBusqueda() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDescripcion2 = new javax.swing.JLabel();
        lblDescripcion1 = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        btnPESearch = new javax.swing.JButton();
        iconBckground = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDescripcion2.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion2.setText("se encuentra pulsando este botón");
        add(lblDescripcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        lblDescripcion1.setFont(new java.awt.Font("Montserrat Medium", 0, 18)); // NOI18N
        lblDescripcion1.setText("La siguiente prueba de escritorio ");
        add(lblDescripcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        lblTitulo.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        lblTitulo.setText("Prueba de escritorio de Busqueda");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 430, 50));

        btnPESearch.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        btnPESearch.setText("Prueba de escritorio");
        btnPESearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPESearchActionPerformed(evt);
            }
        });
        add(btnPESearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 280, 80));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnPESearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPESearchActionPerformed
        try{
            if(Desktop.isDesktopSupported()){
                Desktop desktop = Desktop.getDesktop();
                if(desktop.isSupported(Desktop.Action.BROWSE)){
                desktop.browse(new URI("https://ugye-my.sharepoint.com/:x:/g/personal/alex_quimizpla_ug_edu_ec/EQyNq9Wp5E5Gv8qxagnqohMBB2-hZQTlm6Fzw88ID5V2ZQ?e=69ts6j"));
                }
              }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnPESearchActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPESearch;
    private javax.swing.JLabel iconBckground;
    private javax.swing.JLabel lblDescripcion1;
    private javax.swing.JLabel lblDescripcion2;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
