
package Arreglos;
import java.awt.BorderLayout;
public class JPanelArrgAlg extends javax.swing.JPanel {
    public JPanelArrgAlg() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnInsArr = new javax.swing.JButton();
        btnElmArr = new javax.swing.JButton();
        btnBusArr = new javax.swing.JButton();
        btnModArr = new javax.swing.JButton();
        content = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnInsArr.setBackground(new java.awt.Color(204, 204, 204));
        btnInsArr.setText("Ver Algoritmo Insertar Arreglo");
        btnInsArr.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(255, 255, 255), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204)));
        btnInsArr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsArrActionPerformed(evt);
            }
        });
        add(btnInsArr, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 242, 65));

        btnElmArr.setBackground(new java.awt.Color(204, 204, 204));
        btnElmArr.setText("Ver Algoritmo Eliminar Arreglo");
        btnElmArr.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(255, 255, 255), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204)));
        btnElmArr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnElmArrActionPerformed(evt);
            }
        });
        add(btnElmArr, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 6, 228, 65));

        btnBusArr.setBackground(new java.awt.Color(204, 204, 204));
        btnBusArr.setText("Ver Algoritmo Buscar Arreglo");
        btnBusArr.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(255, 255, 255), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204)));
        btnBusArr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusArrActionPerformed(evt);
            }
        });
        add(btnBusArr, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 77, 242, 66));

        btnModArr.setBackground(new java.awt.Color(204, 204, 204));
        btnModArr.setText("Ver Algoritmo Modificar Arreglo");
        btnModArr.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(255, 255, 255), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204)));
        btnModArr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModArrActionPerformed(evt);
            }
        });
        add(btnModArr, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 77, 228, 66));

        javax.swing.GroupLayout contentLayout = new javax.swing.GroupLayout(content);
        content.setLayout(contentLayout);
        contentLayout.setHorizontalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        contentLayout.setVerticalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );

        add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 149, 488, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnInsArrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsArrActionPerformed
        JPanelAlgInserArr Insertar = new JPanelAlgInserArr();
        Insertar.setSize(488,327); 
        Insertar.setLocation(0,0);
        
        content.removeAll();
        content.add(Insertar, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnInsArrActionPerformed

    private void btnElmArrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElmArrActionPerformed
        JPanelAlgElimArr Eliminar = new JPanelAlgElimArr();
        Eliminar.setSize(488,327); 
        Eliminar.setLocation(0,0);
        
        content.removeAll();
        content.add(Eliminar, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnElmArrActionPerformed

    private void btnBusArrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusArrActionPerformed
      JPanelAlgBuscarArr Buscar = new JPanelAlgBuscarArr();
        Buscar.setSize(488,327); 
        Buscar.setLocation(0,0);
        
        content.removeAll();
        content.add(Buscar, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnBusArrActionPerformed

    private void btnModArrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModArrActionPerformed
        JPanelAlgModArr Modificar = new JPanelAlgModArr();
        Modificar.setSize(488,327); 
        Modificar.setLocation(0,0);
        
        content.removeAll();
        content.add(Modificar, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnModArrActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusArr;
    private javax.swing.JButton btnElmArr;
    private javax.swing.JButton btnInsArr;
    private javax.swing.JButton btnModArr;
    private javax.swing.JPanel content;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
