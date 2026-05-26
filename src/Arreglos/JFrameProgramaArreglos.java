package Arreglos;

import java.awt.Rectangle;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;


public class JFrameProgramaArreglos extends javax.swing.JFrame {
    public JFrameProgramaArreglos(int tamanoArreglo,String nombre) {
    initComponents();
    this.tamanoArreglo = tamanoArreglo;
    this.nombre = nombre;
    initTable();
    this.setLocationRelativeTo(null);
}
    private void initTable(){
    DefaultTableModel model = (DefaultTableModel) JTableArreglo.getModel();
    
    // Limpiar todas las filas existentes
    model.setRowCount(0);

    // Establecer el número de columnas
    model.setColumnCount(1);

    // Establecer el número de filas según el tamaño definido por el usuario
    for (int i = 0; i < tamanoArreglo; i++) {
        model.addRow(new Object[]{});
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        JTableArreglo = new javax.swing.JTable();
        lblArreglo = new javax.swing.JLabel();
        btnEliminar = new javax.swing.JButton();
        btnModifica = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnIngresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JTableArreglo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        JTableArreglo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Arreglos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(JTableArreglo);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 128, 467, 360));

        lblArreglo.setFont(new java.awt.Font("Roboto Condensed", 0, 24)); // NOI18N
        lblArreglo.setText("Programa Arreglos");
        getContentPane().add(lblArreglo, new org.netbeans.lib.awtextra.AbsoluteConstraints(146, 6, -1, 46));

        btnEliminar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 58, -1, 64));

        btnModifica.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnModifica.setText("Modificar");
        btnModifica.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificaActionPerformed(evt);
            }
        });
        getContentPane().add(btnModifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 58, -1, 64));

        btnBuscar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(355, 58, 114, 64));

        btnIngresar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnIngresar.setText("Insertar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        getContentPane().add(btnIngresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 58, -1, 64));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
       ingresarDato();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
       eliminarDato();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnModificaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificaActionPerformed
        modificarDato();
    }//GEN-LAST:event_btnModificaActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscarDato();
    }//GEN-LAST:event_btnBuscarActionPerformed
private void ingresarDato() {
    DefaultTableModel model = (DefaultTableModel) JTableArreglo.getModel();

    // Buscar la primera fila en blanco
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 0) == null || model.getValueAt(i, 0).toString().isEmpty()) {
            String dato = JOptionPane.showInputDialog("Ingrese un dato: ");
            if (dato != null && !dato.isEmpty()) {
                // Insertar el dato en la fila en blanco encontrada
                model.setValueAt(dato, i, 0);
                return;
            }
        }
    }

    // Si no se encuentra una fila en blanco, agregar una nueva fila
    if (model.getRowCount() < tamanoArreglo) {
        String dato = JOptionPane.showInputDialog("Ingrese un dato: ");
        if (dato != null && !dato.isEmpty()) {
            model.addRow(new Object[]{dato});
        }
    } else {
        JOptionPane.showMessageDialog(this, "Se ha alcanzado el límite del arreglo.");
    }
}
    private void modificarDato(){
        DefaultTableModel model = (DefaultTableModel) JTableArreglo.getModel();
        String modificarDato = JOptionPane.showInputDialog("Ingrese el elemento que desea modificar: ");
        if(modificarDato != null && !modificarDato.isEmpty()){
            for (int i = 0; i < model.getRowCount(); i++) {
             if (modificarDato.equals(JTableArreglo.getValueAt(i, 0))) {
                 String nuevoDato = JOptionPane.showInputDialog("Ingrese el nuevo dato: ");
                 if (nuevoDato != null && !nuevoDato.isEmpty()) {
                     model.setValueAt(nuevoDato, i, 0);
                     return;
                 }
                }   
            }
            JOptionPane.showMessageDialog(this, "No se ha encontrado el elemento");
            
        }
    }
    private void eliminarDato(){
        DefaultTableModel model = (DefaultTableModel) JTableArreglo.getModel();
        String eliminarDato = JOptionPane.showInputDialog("Ingrese el elemento que quiera borrar: ");
        if(eliminarDato != null && !eliminarDato.isEmpty()){
            for (int i = 0; i < model.getRowCount(); i++) {
             if (eliminarDato.equals(JTableArreglo.getValueAt(i, 0))) {
                int option = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este dato?","Confirmar eliminación",JOptionPane.YES_NO_OPTION);
                 if (option == JOptionPane.YES_OPTION) {
                     model.removeRow(i);
                     return;
                 }
                }   
            }
            JOptionPane.showMessageDialog(this, "No se ha encontrado el elemento");
            
        }
    }
    private void buscarDato(){
        DefaultTableModel model = (DefaultTableModel) JTableArreglo.getModel();
    String buscarDato = JOptionPane.showInputDialog("Ingrese el elemento que quiera buscar: ");
    if (buscarDato != null && !buscarDato.isEmpty()) {
        for (int i = 0; i < model.getRowCount(); i++) { // Suponiendo que 'arreglo' es tu arreglo de datos
            if (buscarDato.equals(JTableArreglo.getValueAt(i, 0))) {
                JOptionPane.showMessageDialog(this, "El elemento se encuentra en la posición: " + i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "No se ha encontrado el elemento en el arreglo");
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTableArreglo;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnIngresar;
    private javax.swing.JButton btnModifica;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblArreglo;
    // End of variables declaration//GEN-END:variables
    private JTextField textField;
    private ArrayList<Integer> arregloNumerico = new ArrayList<>();
    private int tamanoArreglo;
    private String nombre;
}
