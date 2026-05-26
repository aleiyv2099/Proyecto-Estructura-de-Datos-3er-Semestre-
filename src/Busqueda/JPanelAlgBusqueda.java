package Busqueda;
import java.awt.BorderLayout;
public class JPanelAlgBusqueda extends javax.swing.JPanel {
    public JPanelAlgBusqueda() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnBusSecOrd = new javax.swing.JButton();
        btnBusSecDes = new javax.swing.JButton();
        btnBusBin = new javax.swing.JButton();
        content = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        btnBusSecOrd.setText("Algoritmo Búsqueda Secuencial Ordenada");
        btnBusSecOrd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusSecOrdActionPerformed(evt);
            }
        });
        add(btnBusSecOrd);
        btnBusSecOrd.setBounds(6, 6, 235, 65);

        btnBusSecDes.setText("Algoritmo Búsqueda Sec. Desordenada");
        btnBusSecDes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusSecDesActionPerformed(evt);
            }
        });
        add(btnBusSecDes);
        btnBusSecDes.setBounds(267, 6, 227, 65);

        btnBusBin.setText("Búsqueda Binaria");
        btnBusBin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusBinActionPerformed(evt);
            }
        });
        add(btnBusBin);
        btnBusBin.setBounds(127, 77, 255, 66);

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

        add(content);
        content.setBounds(6, 149, 488, 345);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 500, 500);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBusSecOrdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusSecOrdActionPerformed
        JPanelBusSecOrdenada BusSecOrdenado = new JPanelBusSecOrdenada();
        BusSecOrdenado.setSize(488,327);
        BusSecOrdenado.setLocation(0,0);

        content.removeAll();
        content.add(BusSecOrdenado , BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnBusSecOrdActionPerformed

    private void btnBusSecDesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusSecDesActionPerformed
        JPanelBusSecDesordenada BusSecDesordenado = new JPanelBusSecDesordenada();
        BusSecDesordenado.setSize(488,327);
        BusSecDesordenado.setLocation(0,0);

        content.removeAll();
        content.add(BusSecDesordenado, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnBusSecDesActionPerformed

    private void btnBusBinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusBinActionPerformed
        JPanelBusBin Buscar = new JPanelBusBin();
        Buscar.setSize(488,327);
        Buscar.setLocation(0,0);

        content.removeAll();
        content.add(Buscar, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnBusBinActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusBin;
    private javax.swing.JButton btnBusSecDes;
    private javax.swing.JButton btnBusSecOrd;
    private javax.swing.JPanel content;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
