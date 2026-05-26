package Busqueda;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
public class ProgramaBusqueda extends javax.swing.JFrame {
    private ArrayList<String> arreglo;  // Cambio: Usar ArrayList para almacenar elementos
    private DefaultListModel<String> listModel;  // Cambio: Modelo para la JList
    public ProgramaBusqueda(int tamanoArreglo) {
        this.tamanoArreglo = tamanoArreglo;
        this.arreglo = new ArrayList<>(tamanoArreglo);  // Utilizar el tamaño proporcionado por el usuario
        this.listModel = new DefaultListModel<>();
        initComponents();
        this.setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBusqueda = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListArreglos = new javax.swing.JList<>();
        btnBusquedaSec = new javax.swing.JButton();
        btnBusquedaBin = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnRnking = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblBusqueda.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        lblBusqueda.setText("Búsqueda");
        getContentPane().add(lblBusqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 11, -1, -1));

        jScrollPane1.setViewportView(ListArreglos);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 100, 260, 290));

        btnBusquedaSec.setText("Búsqueda Secuencial ");
        btnBusquedaSec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusquedaSecActionPerformed(evt);
            }
        });
        getContentPane().add(btnBusquedaSec, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 180, 44));

        btnBusquedaBin.setText("Búsqueda Binaria");
        btnBusquedaBin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusquedaBinActionPerformed(evt);
            }
        });
        getContentPane().add(btnBusquedaBin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 180, 43));

        btnAgregar.setText("Agregar Elementos");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, 34));

        btnRnking.setText("Ranking de elementos");
        btnRnking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnkingActionPerformed(evt);
            }
        });
        getContentPane().add(btnRnking, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 410, -1, 34));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBusquedaSecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusquedaSecActionPerformed
    
    String elementoBuscado = JOptionPane.showInputDialog(this, "Ingrese el elemento a buscar:");
    long inicio = System.nanoTime(); // Captura el tiempo de inicio
    if (elementoBuscado != null && !elementoBuscado.isEmpty()) {
        int i = 0;
        boolean bandera = false;

        while (i < arreglo.size() && !bandera) {
            if (arreglo.get(i).equals(elementoBuscado)) {
                bandera = true;
            } else {
                i++;
            }
        }
    long fin = System.nanoTime(); // Captura el tiempo de finalización
    tiempoBusquedaSecuencial = fin - inicio; // Calcula la duración de la búsqueda
        if (bandera) {
            JOptionPane.showMessageDialog(this, "El elemento está en la posición: " + i);
        } else {
            JOptionPane.showMessageDialog(this, "El elemento no está en el arreglo.");
        }
    }

    JOptionPane.showMessageDialog(this, "Tiempo de búsqueda secuencial: " + tiempoBusquedaSecuencial + " nanosegundos");
    }//GEN-LAST:event_btnBusquedaSecActionPerformed

    private void btnBusquedaBinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusquedaBinActionPerformed
    JOptionPane.showMessageDialog(this, "Ordenando el arreglo. Esto puede llevar un momento...");
    Thread ordenarThread = new Thread(() -> {
        ordenarArreglo(); // Ordenar el arreglo

        // Actualizar la JList con el arreglo ordenado
        SwingUtilities.invokeLater(() -> {
            actualizarListArreglos();
            JOptionPane.showMessageDialog(this, "Arreglo ordenado. Realizando búsqueda binaria...");
            realizarBusquedaBinaria();
        });
    });
    ordenarThread.start();
    }//GEN-LAST:event_btnBusquedaBinActionPerformed
private void realizarBusquedaBinaria() { 
    String elementoBuscado = JOptionPane.showInputDialog(this, "Ingrese el elemento a buscar:");
    long inicio = System.nanoTime(); // Captura el tiempo de inicio
    if (elementoBuscado != null && !elementoBuscado.isEmpty()) {
        int izquierda = 0;
        int derecha = arreglo.size() - 1;
        int central;
        boolean encontrado = false;

        while (izquierda <= derecha && !encontrado) {
            central = (izquierda + derecha) / 2;

            if (arreglo.get(central).equals(elementoBuscado)) {
                encontrado = true;
            } else if (arreglo.get(central).compareTo(elementoBuscado) > 0) {
                derecha = central - 1;
            } else {
                izquierda = central + 1;
            }
        }
        long fin = System.nanoTime(); // Captura el tiempo de finalización
        tiempoBusquedaBinaria = fin - inicio; // Calcula la duración de la búsqueda
        if (encontrado) {
            JOptionPane.showMessageDialog(this, "Valor encontrado en la posición: " + izquierda);
        } else {
            JOptionPane.showMessageDialog(this, "Valor no encontrado");
        }
    }
    

    JOptionPane.showMessageDialog(this, "Tiempo de búsqueda binaria: " + tiempoBusquedaBinaria + " nanosegundos");
}
private void ordenarArreglo() {
    int n = arreglo.size();
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arreglo.get(j).compareTo(arreglo.get(j + 1)) > 0) {
                // Intercambiar elementos si están en el orden incorrecto
                String temp = arreglo.get(j);
                arreglo.set(j, arreglo.get(j + 1));
                arreglo.set(j + 1, temp);
            }
        }
    }
}
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        if (arreglo.size() < tamanoArreglo) {
            String nuevoElemento = JOptionPane.showInputDialog(this, "Ingrese un nuevo elemento:");
            if (nuevoElemento != null && !nuevoElemento.isEmpty()) {
                arreglo.add(nuevoElemento);
                // Actualizar la JList
                actualizarListArreglos();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Se ha alcanzado el límite máximo de elementos.");
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnRnkingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnkingActionPerformed
      JOptionPane.showMessageDialog(this, "Tiempo de búsqueda secuencial: " + tiempoBusquedaSecuencial + " nanosegundos\n" +
                                          "Tiempo de búsqueda binaria: " + tiempoBusquedaBinaria + " nanosegundos");
    }//GEN-LAST:event_btnRnkingActionPerformed
    private void actualizarListArreglos() {
        listModel.clear();
        for (String elemento : arreglo) {
            listModel.addElement(elemento);
        }
        // Asignar el nuevo modelo a la JList
        ListArreglos.setModel(listModel);
    }

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<String> ListArreglos;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBusquedaBin;
    private javax.swing.JButton btnBusquedaSec;
    private javax.swing.JButton btnRnking;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBusqueda;
    // End of variables declaration//GEN-END:variables
    private int tamanoArreglo;
    private long tiempoBusquedaSecuencial;
    private long tiempoBusquedaBinaria;

}
