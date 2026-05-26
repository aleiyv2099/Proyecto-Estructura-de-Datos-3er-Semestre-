package Busqueda;
public class JPanelBusSecDesordenada extends javax.swing.JPanel {
    public JPanelBusSecDesordenada() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jTextArea1.setRows(5);
        jTextArea1.setText("I=1 \nBANDERA = Falso\n1.Repetir mientras (I< N) y (BANDERA = \nFALSO)\n        Si V[i] = x entonces\n                    Hacer BANDERA = VERDADERO\n             Si No Hacer I = I +1 \nFin del condicional 1   \n2.Si BANDERA = VERDADERO  entonces\nEscribir el elemento ¨El elemento esta en la \nposición I\nSi No escribir El elemento no esta en el arreglo¨ \nFin del condicional del paso 2\n");
        jTextArea1.setPreferredSize(new java.awt.Dimension(488, 327));
        jScrollPane1.setViewportView(jTextArea1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
