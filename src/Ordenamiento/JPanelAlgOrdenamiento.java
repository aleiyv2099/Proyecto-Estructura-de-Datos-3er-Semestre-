package Ordenamiento;
import java.awt.BorderLayout;
public class JPanelAlgOrdenamiento extends javax.swing.JPanel {
    public JPanelAlgOrdenamiento() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnOrdBur = new javax.swing.JButton();
        btnOrdSel = new javax.swing.JButton();
        btnOrdIns = new javax.swing.JButton();
        btnOrdQuick = new javax.swing.JButton();
        content = new javax.swing.JPanel();
        iconBckground = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnOrdBur.setText("Algoritmo Ordenamiento Burbuja");
        btnOrdBur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdBurActionPerformed(evt);
            }
        });
        add(btnOrdBur, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 242, 65));

        btnOrdSel.setText("Algoritmo Ordenamiento Selección");
        btnOrdSel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdSelActionPerformed(evt);
            }
        });
        add(btnOrdSel, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 6, 228, 65));

        btnOrdIns.setText("Algoritmo Ordenamiento Inserción");
        btnOrdIns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdInsActionPerformed(evt);
            }
        });
        add(btnOrdIns, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 77, 242, 66));

        btnOrdQuick.setText("Algoritmo Ordenamiento Quicksort");
        btnOrdQuick.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdQuickActionPerformed(evt);
            }
        });
        add(btnOrdQuick, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 77, 228, 66));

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

        add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 149, 488, -1));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnOrdBurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdBurActionPerformed
        JPanelOrdBurbuja Burbuja = new JPanelOrdBurbuja();
        Burbuja.setSize(488,327);
        Burbuja.setLocation(0,0);

        content.removeAll();
        content.add(Burbuja, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnOrdBurActionPerformed

    private void btnOrdSelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdSelActionPerformed
        JPanelOrdSeleccion Seleccion = new JPanelOrdSeleccion();
        Seleccion.setSize(488,327);
        Seleccion.setLocation(0,0);

        content.removeAll();
        content.add(Seleccion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnOrdSelActionPerformed

    private void btnOrdInsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdInsActionPerformed
        JPanelOrdInsercion Insercion = new JPanelOrdInsercion();
        Insercion.setSize(488,327);
        Insercion.setLocation(0,0);

        content.removeAll();
        content.add(Insercion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnOrdInsActionPerformed

    private void btnOrdQuickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdQuickActionPerformed
        JPanelOrdQuicksort Quicksort = new JPanelOrdQuicksort();
        Quicksort.setSize(488,327);
        Quicksort.setLocation(0,0);

        content.removeAll();
        content.add(Quicksort, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnOrdQuickActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnOrdBur;
    private javax.swing.JButton btnOrdIns;
    private javax.swing.JButton btnOrdQuick;
    private javax.swing.JButton btnOrdSel;
    private javax.swing.JPanel content;
    private javax.swing.JLabel iconBckground;
    // End of variables declaration//GEN-END:variables
}
