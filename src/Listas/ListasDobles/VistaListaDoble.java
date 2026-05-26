package Listas.ListasDobles;
import Controlador.Datos;
import Controlador.NodoDoble;
import Modelo.ListaDoble;
import java.awt.Component;
import javax.swing.JOptionPane;
public class VistaListaDoble extends javax.swing.JFrame {
    private ListaDoble lista;
    public void setLocationRelativeTo(Component c) {
        super.setLocationRelativeTo(c);}    
    public VistaListaDoble() {
        this.setTitle("Listas Doblemente Enlazadas");
        initComponents();
        lista = new ListaDoble();
        setLocationRelativeTo(this);}      
    public void establecerFin(){
        Datos client = new Datos(nombre.getText());
        lista.insertarFinal(client);
        JOptionPane.showMessageDialog(null,"Se agrego un elemento al final de la lista");
        nombre.setText(null);
       panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));}    
    public void buscar(String nombrebus){
        NodoDoble nodoEncontrado = lista.buscar(nombrebus);
        if (nodoEncontrado != null) {
        JOptionPane.showMessageDialog(null,"Nodo encontrado: " + nodoEncontrado.getDato().toString());
        }else{
            JOptionPane.showMessageDialog(null,"nodo no encontrado" );
        }}   
    public void mostrar(){
        jTextArea1.setText(lista.leer());
        panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));    }    
    public void eliminar(String nombreEliminar) {
    NodoDoble nodoEliminar = lista.buscar(nombreEliminar);
    if (nodoEliminar != null) {
        lista.eliminar(nodoEliminar);
        JOptionPane.showMessageDialog(null, "Se Eliminó el elemento");
        panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));
    } else {
        JOptionPane.showMessageDialog(null, "Nodo no encontrado");
    }}
    public void eliminar(){
        int valor =Integer.parseInt(JOptionPane.showInputDialog("Ingrese posicion de nodo a eliminar")) ;
        lista.eliminar(valor);
       panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));
       JOptionPane.showMessageDialog(null, "Se Elimino el elemento");        }    
    public void eliminar2(){
        lista.eliminarFinal();
       panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));
        JOptionPane.showMessageDialog(null, "Elemento Eliminada");  }
    public void modificar(){
    String valor =JOptionPane.showInputDialog("ingrese cedula del elemento");
            Datos client = new Datos(nombre.getText());
            lista.modificar(valor, client);
            JOptionPane.showMessageDialog(rootPane,"Elemento Modificado");
           panel.setViewportView(new DibujoNodoDoble(lista.size(), "", lista));
            nombre.setText(null);    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        nombre = new javax.swing.JTextField();
        agregar = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        mostrar = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        panel = new javax.swing.JScrollPane();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Listas Doblemente Enlazada");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, -1, -1));

        jLabel2.setText("Nombres:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));
        jPanel1.add(nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 30, 141, -1));

        agregar.setText("Agregar Fin");
        agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarActionPerformed(evt);
            }
        });
        jPanel1.add(agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        jButton3.setText("Eliminar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        mostrar.setText("Mostrar");
        mostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarActionPerformed(evt);
            }
        });
        jPanel1.add(mostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jButton6.setText("Limpiar");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, 190, 160));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(205, 46, 46));
        jLabel3.setText("Grafico:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, -1, -1));

        jButton1.setText("Buscar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, -1, -1));

        panel.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 540, 110));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 560, 370));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 370));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        establecerFin();
    }//GEN-LAST:event_agregarActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        eliminar();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void mostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mostrarActionPerformed
        mostrar();
    }//GEN-LAST:event_mostrarActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        jTextArea1.setText(null);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String nombreBuscar = nombre.getText(); 
        buscar(nombreBuscar);
    }//GEN-LAST:event_jButton1ActionPerformed
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VistaListaDoble.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaListaDoble.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaListaDoble.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaListaDoble.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaListaDoble().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JButton mostrar;
    private javax.swing.JTextField nombre;
    private javax.swing.JScrollPane panel;
    // End of variables declaration//GEN-END:variables
    }



