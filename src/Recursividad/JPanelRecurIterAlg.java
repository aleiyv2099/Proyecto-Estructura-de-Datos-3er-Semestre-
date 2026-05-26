package Recursividad;
import java.awt.BorderLayout;
public class JPanelRecurIterAlg extends javax.swing.JPanel {
    public JPanelRecurIterAlg() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnRecurs = new javax.swing.JButton();
        btnIter = new javax.swing.JButton();
        content = new javax.swing.JPanel();
        iconBckground = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnRecurs.setText("Algoritmo Recursividad");
        btnRecurs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecursActionPerformed(evt);
            }
        });
        add(btnRecurs, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 16, 248, 88));

        btnIter.setText("Algoritmo Iteración");
        btnIter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIterActionPerformed(evt);
            }
        });
        add(btnIter, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 16, 234, 88));

        javax.swing.GroupLayout contentLayout = new javax.swing.GroupLayout(content);
        content.setLayout(contentLayout);
        contentLayout.setHorizontalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        contentLayout.setVerticalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 345, Short.MAX_VALUE)
        );

        add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 139, 488, -1));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnRecursActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecursActionPerformed
        JPanelRecAlg Recursivo = new JPanelRecAlg();
        Recursivo.setSize(488,327);
        Recursivo.setLocation(0,0);

        content.removeAll();
        content.add(Recursivo, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnRecursActionPerformed

    private void btnIterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIterActionPerformed
        JPanelIterAlg Iteracion = new JPanelIterAlg();
        Iteracion.setSize(488,327);
        Iteracion.setLocation(0,0);

        content.removeAll();
        content.add(Iteracion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnIterActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIter;
    private javax.swing.JButton btnRecurs;
    private javax.swing.JPanel content;
    private javax.swing.JLabel iconBckground;
    // End of variables declaration//GEN-END:variables
}
