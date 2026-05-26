
package Inicio;
public class IniciodeSesionbonito extends javax.swing.JFrame {
    public IniciodeSesionbonito() {
        initComponents();
        this.setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JPanelInicioSesion = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        txtContrasenia = new javax.swing.JPasswordField();
        txtCorreo = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        lblOlvdPass = new javax.swing.JLabel();
        chkRecordar = new javax.swing.JCheckBox();
        iconSWLogo = new javax.swing.JLabel();
        iconFacUG = new javax.swing.JLabel();
        iconlogoUG = new javax.swing.JLabel();
        btnRegistro = new javax.swing.JButton();
        btnIngresar1 = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JPanelInicioSesion.setBackground(new java.awt.Color(255, 255, 255));
        JPanelInicioSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JPanelInicioSesion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblUsuario.setFont(new java.awt.Font("Source Sans Pro SemiBold", 0, 24)); // NOI18N
        lblUsuario.setText("Correo");
        JPanelInicioSesion.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 131, -1));

        txtContrasenia.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtContrasenia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContraseniaActionPerformed(evt);
            }
        });
        JPanelInicioSesion.add(txtContrasenia, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 310, 250, 31));

        txtCorreo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtCorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCorreoActionPerformed(evt);
            }
        });
        JPanelInicioSesion.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 250, 31));

        lblPassword.setFont(new java.awt.Font("Source Sans Pro SemiBold", 0, 24)); // NOI18N
        lblPassword.setText("Contraseña:");
        JPanelInicioSesion.add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, -1, -1));

        lblOlvdPass.setFont(new java.awt.Font("Source Sans Pro Light", 0, 12)); // NOI18N
        lblOlvdPass.setText("Cambiar contraseña");
        JPanelInicioSesion.add(lblOlvdPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 373, 188, -1));

        chkRecordar.setBackground(new java.awt.Color(255, 255, 255));
        chkRecordar.setText("Recordarme");
        JPanelInicioSesion.add(chkRecordar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 347, -1, -1));

        iconSWLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/logo ug SW207x53.jpeg"))); // NOI18N
        JPanelInicioSesion.add(iconSWLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        iconFacUG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/logoFacUG77x77.jpeg"))); // NOI18N
        JPanelInicioSesion.add(iconFacUG, new org.netbeans.lib.awtextra.AbsoluteConstraints(417, 6, -1, -1));

        iconlogoUG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/logoUG175x157.jpeg"))); // NOI18N
        JPanelInicioSesion.add(iconlogoUG, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, -1, 193));

        btnRegistro.setBackground(new java.awt.Color(255, 51, 51));
        btnRegistro.setText("Registro");
        btnRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistroActionPerformed(evt);
            }
        });
        JPanelInicioSesion.add(btnRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 400, 190, 32));

        btnIngresar1.setBackground(new java.awt.Color(0, 165, 252));
        btnIngresar1.setText("Ingresar");
        btnIngresar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresar1ActionPerformed(evt);
            }
        });
        JPanelInicioSesion.add(btnIngresar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 400, 190, 32));

        getContentPane().add(JPanelInicioSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 50, 500, 480));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/paisaje1024x577.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtContraseniaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContraseniaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContraseniaActionPerformed

    private void btnRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistroActionPerformed
      Registrobonito1 registro = new Registrobonito1();
      registro.setVisible(true);
      dispose();
    }//GEN-LAST:event_btnRegistroActionPerformed

    private void txtCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoActionPerformed

    private void btnIngresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresar1ActionPerformed
      MenuProyecto menu = new MenuProyecto();
      menu.setVisible(true);
      dispose();
    }//GEN-LAST:event_btnIngresar1ActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(IniciodeSesionbonito.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IniciodeSesionbonito.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IniciodeSesionbonito.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IniciodeSesionbonito.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IniciodeSesionbonito().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel JPanelInicioSesion;
    private javax.swing.JLabel background;
    private javax.swing.JButton btnIngresar1;
    private javax.swing.JButton btnRegistro;
    private javax.swing.JCheckBox chkRecordar;
    private javax.swing.JLabel iconFacUG;
    private javax.swing.JLabel iconSWLogo;
    private javax.swing.JLabel iconlogoUG;
    private javax.swing.JLabel lblOlvdPass;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPasswordField txtContrasenia;
    private javax.swing.JTextField txtCorreo;
    // End of variables declaration//GEN-END:variables
}
