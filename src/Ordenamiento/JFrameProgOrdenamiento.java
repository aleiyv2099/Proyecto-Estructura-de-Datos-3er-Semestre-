package Ordenamiento;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
public class JFrameProgOrdenamiento extends javax.swing.JFrame {
    

    // Nuevo constructor que acepta el tamaño del arreglo como parámetro
    public JFrameProgOrdenamiento(int arraySize) {
        this.arraySize = arraySize;
        this.arreglo = new int[arraySize];
        initComponents();
        this.setLocationRelativeTo(null);
    }
    public JFrameProgOrdenamiento() {
        initComponents();
        this.dispose();
    }
    private void agregarElementoAlArreglo(int elemento) {
    if (!arregloLleno()) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == 0) {
                arreglo[i] = elemento;
                break;
            }
        }
        actualizarListaArreglo();
    } else {
        JOptionPane.showMessageDialog(null, "No se pueden agregar más elementos. El arreglo está lleno.");
        }
    }

    private boolean arregloLleno() {
        for (int elemento : arreglo) {
            if (elemento == 0) {
                return false; // El arreglo no está lleno
            }
        }
        return true; // El arreglo está lleno
    }
    private void actualizarListaArreglo() {
    DefaultListModel<String> model = new DefaultListModel<>();
    for (int elemento : arreglo) {
        if (elemento != 0) {
            model.addElement(String.valueOf(elemento));
        }
    }
    ListArreglo.setModel(model);
    }
    private void actualizarListaArregloOrdenado(int[] arregloOrdenado) {
        DefaultListModel<String> model = new DefaultListModel<>();
        for (int elemento : arregloOrdenado) {
            if (elemento != 0) {
                model.addElement(String.valueOf(elemento));
            }
        }
        ListArregloOrdenado.setModel(model);
    }
    private void limpiarListArregloOrdenado() {
    DefaultListModel<String> model = new DefaultListModel<>();
    ListArregloOrdenado.setModel(model);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListArreglo = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        ListArregloOrdenado = new javax.swing.JList<>();
        BtnOrdBurbuja = new javax.swing.JButton();
        BtnOrdSeleccion = new javax.swing.JButton();
        BtnOrdInsercion = new javax.swing.JButton();
        BtnOrdQuicksort = new javax.swing.JButton();
        BtnAgregar = new javax.swing.JButton();
        BtnRnking = new javax.swing.JButton();
        BtnLimpiarArreglo = new javax.swing.JButton();
        iconBckground = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 36)); // NOI18N
        jLabel1.setText("Ordenamiento");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 22, -1, -1));

        jScrollPane1.setViewportView(ListArreglo);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 200, 240));

        jScrollPane2.setViewportView(ListArregloOrdenado);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 210, 200, 240));

        BtnOrdBurbuja.setText("Método Burbuja");
        BtnOrdBurbuja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOrdBurbujaActionPerformed(evt);
            }
        });
        getContentPane().add(BtnOrdBurbuja, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 211, 36));

        BtnOrdSeleccion.setText("Método Selección");
        BtnOrdSeleccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOrdSeleccionActionPerformed(evt);
            }
        });
        getContentPane().add(BtnOrdSeleccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 80, 211, 36));

        BtnOrdInsercion.setText("Método Inserción");
        BtnOrdInsercion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOrdInsercionActionPerformed(evt);
            }
        });
        getContentPane().add(BtnOrdInsercion, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 124, 211, 36));

        BtnOrdQuicksort.setText("Método Quicksort");
        BtnOrdQuicksort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOrdQuicksortActionPerformed(evt);
            }
        });
        getContentPane().add(BtnOrdQuicksort, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 124, 211, 36));

        BtnAgregar.setText("Agregar elemento");
        BtnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAgregarActionPerformed(evt);
            }
        });
        getContentPane().add(BtnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(112, 170, -1, 32));

        BtnRnking.setText("Resultados Ranking");
        BtnRnking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRnkingActionPerformed(evt);
            }
        });
        getContentPane().add(BtnRnking, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 460, -1, 30));

        BtnLimpiarArreglo.setText("Limpiar Arreglo Ordenado");
        BtnLimpiarArreglo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLimpiarArregloActionPerformed(evt);
            }
        });
        getContentPane().add(BtnLimpiarArreglo, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, -1, 30));

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        getContentPane().add(iconBckground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void ordenarBurbuja() {
    tiempoInicio = System.nanoTime();
    int n = arreglo.length;
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arreglo[j] > arreglo[j + 1]) {
                // intercambiar arreglo[j] y arreglo[j+1]
                int temp = arreglo[j];
                arreglo[j] = arreglo[j + 1];
                arreglo[j + 1] = temp;
            }
        }
    }
    tiempoFin = System.nanoTime();
    tiempoBurbuja = tiempoFin - tiempoInicio;
    actualizarListaArregloOrdenado(arreglo);
}

private void ordenarSeleccion() {
    tiempoInicio = System.nanoTime();
    int n = arreglo.length;
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (arreglo[j] < arreglo[minIndex]) {
                minIndex = j;
            }
        }
        // intercambiar arreglo[i] y arreglo[minIndex]
        int temp = arreglo[i];
        arreglo[i] = arreglo[minIndex];
        arreglo[minIndex] = temp;
    }
    tiempoFin = System.nanoTime();
    tiempoSeleccion = tiempoFin - tiempoInicio;
    actualizarListaArregloOrdenado(arreglo);
}

private void ordenarInsercion() {
    tiempoInicio = System.nanoTime();
    int n = arreglo.length;
    for (int i = 1; i < n; ++i) {
        int key = arreglo[i];
        int j = i - 1;

        while (j >= 0 && arreglo[j] > key) {
            arreglo[j + 1] = arreglo[j];
            j = j - 1;
        }
        arreglo[j + 1] = key;
    }
    tiempoFin = System.nanoTime();
    tiempoInsercion = tiempoFin - tiempoInicio;
    actualizarListaArregloOrdenado(arreglo);
}

private void ordenarQuicksort(int low, int high) {
    tiempoInicio = System.nanoTime();
    if (low < high) {
        int pi = partition(low, high);

        ordenarQuicksort(low, pi - 1);
        ordenarQuicksort(pi + 1, high);

        tiempoFin = System.nanoTime();
        tiempoQuicksort = tiempoFin - tiempoInicio;
        actualizarListaArregloOrdenado(arreglo);
    }
}
private int partition(int low, int high) {
    int pivot = arreglo[high];
    int i = (low - 1);

    for (int j = low; j < high; j++) {
        if (arreglo[j] < pivot) {
            i++;

            // intercambiar arreglo[i] y arreglo[j]
            int temp = arreglo[i];
            arreglo[i] = arreglo[j];
            arreglo[j] = temp;
        }
    }
    // intercambiar arreglo[i + 1] y arreglo[high] (o el pivote)
    int temp = arreglo[i + 1];
    arreglo[i + 1] = arreglo[high];
    arreglo[high] = temp;

    return i + 1;
}
    
    private void BtnOrdBurbujaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOrdBurbujaActionPerformed
      ordenarBurbuja();
    }//GEN-LAST:event_BtnOrdBurbujaActionPerformed

    private void BtnOrdSeleccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOrdSeleccionActionPerformed
        ordenarSeleccion();
    }//GEN-LAST:event_BtnOrdSeleccionActionPerformed

    private void BtnOrdInsercionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOrdInsercionActionPerformed
        ordenarInsercion();
    }//GEN-LAST:event_BtnOrdInsercionActionPerformed

    private void BtnOrdQuicksortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOrdQuicksortActionPerformed
        ordenarQuicksort(0, arreglo.length - 1);
    }//GEN-LAST:event_BtnOrdQuicksortActionPerformed

    private void BtnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAgregarActionPerformed
        try {
        String elementoStr = JOptionPane.showInputDialog("Ingrese el elemento a agregar:");
        int elemento = Integer.parseInt(elementoStr);
        agregarElementoAlArreglo(elemento);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido como elemento.");
    }
    }//GEN-LAST:event_BtnAgregarActionPerformed

    private void BtnRnkingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRnkingActionPerformed
    String resultados = "Resultados Ranking:\n";
    resultados += "Método Burbuja: " + tiempoBurbuja + " nanosegundos\n";
    resultados += "Método Selección: " + tiempoSeleccion + " nanosegundos\n";
    resultados += "Método Inserción: " + tiempoInsercion + " nanosegundos\n";
    resultados += "Método Quicksort: " + tiempoQuicksort + " nanosegundos\n";
    
    JOptionPane.showMessageDialog(null, resultados);
    }//GEN-LAST:event_BtnRnkingActionPerformed

    private void BtnLimpiarArregloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLimpiarArregloActionPerformed
        limpiarListArregloOrdenado();
    }//GEN-LAST:event_BtnLimpiarArregloActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAgregar;
    private javax.swing.JButton BtnLimpiarArreglo;
    private javax.swing.JButton BtnOrdBurbuja;
    private javax.swing.JButton BtnOrdInsercion;
    private javax.swing.JButton BtnOrdQuicksort;
    private javax.swing.JButton BtnOrdSeleccion;
    private javax.swing.JButton BtnRnking;
    private javax.swing.JList<String> ListArreglo;
    private javax.swing.JList<String> ListArregloOrdenado;
    private javax.swing.JLabel iconBckground;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
    private int[] arreglo;
    private int arraySize;
    private long tiempoBurbuja;
    private long tiempoSeleccion;
    private long tiempoInsercion;
    private long tiempoQuicksort;
    private long tiempoInicio;
    private long tiempoFin;
}
