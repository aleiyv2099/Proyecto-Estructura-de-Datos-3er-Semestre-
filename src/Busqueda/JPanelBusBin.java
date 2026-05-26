package Busqueda;
public class JPanelBusBin extends javax.swing.JPanel {
    public JPanelBusBin() {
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
        jTextArea1.setText("Inicio\n        izq ← 0\n        der ← N - 1\n        central ← (izq+der)/2\n        mientras (izq <= der) y \n        (A[central] <> clave) hacer\n           si clave < A[central] entonces\n                    der ← central –1 // mover a subvector izq.\n           sino\n                    izq ← central +1 // mover a subvector der.\n           fin_si\n              central ← (izq+der)/2\n         fin_mientras\n         si clave = A[central] entonces\n             escribir “Valor encontrado en: “, \n             central\n          sino\n             escribri “Valor no encontrado”\n          fin_si\nFin\n\n");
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
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 327, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
