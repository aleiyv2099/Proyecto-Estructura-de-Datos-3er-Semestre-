package Recursividad;
import javax.swing.JOptionPane;
public class JFrameProgIteracion extends javax.swing.JFrame {
    public JFrameProgIteracion() {
        initComponents();
        this.setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblIteracion = new javax.swing.JLabel();
        lblElementosArr = new javax.swing.JLabel();
        txtElementos = new javax.swing.JTextField();
        lblOrdenarArrg = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listArreglo = new javax.swing.JList<>();
        btnOrdenar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblIteracion.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 36)); // NOI18N
        lblIteracion.setText("Iteración");
        getContentPane().add(lblIteracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 51, -1, -1));

        lblElementosArr.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        lblElementosArr.setText("Ingrese elementos para el arreglo:");
        getContentPane().add(lblElementosArr, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 126, -1, -1));

        txtElementos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtElementosActionPerformed(evt);
            }
        });
        getContentPane().add(txtElementos, new org.netbeans.lib.awtextra.AbsoluteConstraints(283, 126, 205, -1));

        lblOrdenarArrg.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        lblOrdenarArrg.setText("Ordenar arreglo");
        getContentPane().add(lblOrdenarArrg, new org.netbeans.lib.awtextra.AbsoluteConstraints(49, 189, -1, -1));

        jScrollPane1.setViewportView(listArreglo);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(49, 219, 422, 230));

        btnOrdenar.setText("Ordenar");
        btnOrdenar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdenarActionPerformed(evt);
            }
        });
        getContentPane().add(btnOrdenar, new org.netbeans.lib.awtextra.AbsoluteConstraints(184, 189, 112, -1));

        btnAgregar.setText("Agregar elemento");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(184, 154, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnOrdenarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenarActionPerformed
    // Verificar que el arreglo no sea nulo y tenga al menos un elemento
    if (arreglo != null && arreglo.length > 0) {
        // Llamar a la función iterativa para ordenar el arreglo
        ordenarArregloIterativo(arreglo);
        listArreglo.setListData(arreglo); // Actualizar la visualización en el JList o realizar otras operaciones según tus necesidades
    } else {
        JOptionPane.showMessageDialog(null, "El arreglo está vacío o nulo.");
    }
    }//GEN-LAST:event_btnOrdenarActionPerformed
    // Algoritmo de ordenamiento iterativo (Selección)
    private void ordenarArregloIterativo(String[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;

            for (int j = i + 1; j < n; j++) {
                if (Integer.parseInt(arr[j]) < Integer.parseInt(arr[indiceMinimo])) {
                    indiceMinimo = j;
                }
            }

            if (indiceMinimo != i) {
                String temp = arr[i];
                arr[i] = arr[indiceMinimo];
                arr[indiceMinimo] = temp;
            }
        }
    }
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
          try {
        int tamano = Integer.parseInt(txtElementos.getText()); 
        if (tamano > 0) {
            // Crear un nuevo arreglo con el tamaño proporcionado por el usuario
            arreglo = new String[tamano];

            // Solicitar al usuario que ingrese cada elemento en el bucle for
            for (int i = 0; i < tamano; i++) {
                String nuevoElemento = JOptionPane.showInputDialog("Ingrese el elemento " + (i + 1) + ":");

                // Verificar que el usuario no haya cancelado la entrada
                if (nuevoElemento != null) {
                    arreglo[i] = nuevoElemento;
                } else {
                    // Si el usuario cancela la entrada, detener el bucle
                    break;
                }
            }

            listArreglo.setListData(arreglo);

            txtElementos.setEditable(false);
        } else {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un tamaño mayor que cero.");
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido en el campo de tamaño.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al agregar los elementos.");
    }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void txtElementosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtElementosActionPerformed

    }//GEN-LAST:event_txtElementosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnOrdenar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblElementosArr;
    private javax.swing.JLabel lblIteracion;
    private javax.swing.JLabel lblOrdenarArrg;
    private javax.swing.JList<String> listArreglo;
    private javax.swing.JTextField txtElementos;
    // End of variables declaration//GEN-END:variables
    private String[] arreglo;
}
