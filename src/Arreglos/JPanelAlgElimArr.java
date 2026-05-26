
package Arreglos;
public class JPanelAlgElimArr extends javax.swing.JPanel {
    public JPanelAlgElimArr() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jTextArea1.setRows(5);
        jTextArea1.setText("1 Hacer I ← 1\n2 Mientras ( I ≤ N ) y ( X ≠ V[I]) Repetir\n \tHacer I ← I + 1\n3 {Fin del ciclo del paso 2}\n4 Si ( ( I > N ) {No se encontró el valor buscado}\n   entonces\n         Escribir “El valor X no se encuentra en el arreglo”\n    si no\n    4.1 Repetir con K desde I hasta ( N - 1 )\n          Hacer V [K] ← V [K + 1]\n    4.2 {Fin del ciclo del paso 4.1} \n          Hacer N ← N - 1\n5 {Fin del condicional del paso 4} ");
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
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 335, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
