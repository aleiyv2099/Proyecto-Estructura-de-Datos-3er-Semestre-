package Ordenamiento;
public class JPanelOrdQuicksort extends javax.swing.JPanel {
    public JPanelOrdQuicksort() {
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
        jTextArea2.setText("public void Quicksort(int matrix[],int a,int b){\n        this.matrix = new int[matrix.length];\n        int cambio;\n        int izq = a;\n        int der = b;\n        int pivot = matrix[(izq+der)/2];\n        do{\n            while(matrix[izq] < pivot){\n                izq++;\n            }\n            while(matrix[der] > pivot){\n                der--;\n            } \n            if(izq <= der){\n                cambio = matrix[izq];\n                matrix[izq] = matrix[der];\n                matrix[der] = cambio;\n                izq++;\n                der--;\n            }\n        }while(izq <= der);\n        if(a < der){\n            Quicksort(matrix, a, der);\n        }\n        if(izq < b){\n            Quicksort(matrix, izq, b);\n        }\n        this.matrix = matrix;\n    }");
        jTextArea2.setPreferredSize(new java.awt.Dimension(488, 327));
        jScrollPane2.setViewportView(jTextArea2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea2;
    // End of variables declaration//GEN-END:variables
}
