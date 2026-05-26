package Recursividad;
public class JPanelRecAlg extends javax.swing.JPanel {
    public JPanelRecAlg() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();

        jTextArea2.setColumns(20);
        jTextArea2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextArea2.setRows(5);
        jTextArea2.setText("Si inicio > fin:\n        Devolver -1  # Elemento no encontrado\n    medio = (inicio + fin) / 2\n    Si arreglo[medio] es igual a elemento:\n        Devolver medio  # Elemento encontrado en la \n        posición medio\n    Si arreglo[medio] > elemento:\n        # Buscar en la mitad izquierda del arreglo\n        Devolver BusquedaBinariaRecursiva(arreglo, inicio, \n        medio - 1, elemento)\n    Sino:\n        # Buscar en la mitad derecha del arreglo\n        Devolver BusquedaBinariaRecursiva(arreglo, medio + 1,\n        fin, elemento)\nFin Función");
        jTextArea2.setPreferredSize(new java.awt.Dimension(488, 327));
        jScrollPane2.setViewportView(jTextArea2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 502, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea2;
    // End of variables declaration//GEN-END:variables
}
