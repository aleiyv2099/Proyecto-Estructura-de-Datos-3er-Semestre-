package Listas.ListasSimples;
import Controlador.Datos;
import Modelo.ListaSimple;
import java.awt.Component;
import java.util.Vector;
import javax.swing.JOptionPane;
public class VistaListaSimple extends javax.swing.JFrame {
    Vector<Object>listaNodo;
    public void setLocationRelativeto(Component c){
        super.setLocationRelativeTo(c);
    }
    public VistaListaSimple() {
       initComponents();
       listaNodo=new Vector<Object>();
       listasElementos();
       listaMetodos();
       setLocationRelativeTo(this);
    }
    ListaSimple a=new ListaSimple();   
    public void agregarElementos(){
        Datos c=new Datos(txtnombre.getText());
        a.insertar(c);
        limpiar();
        jSPGraficos.setViewportView(new PaintDibujo(a.size(),"d",a));       
    }
    public void listasElementos(){
        jTextArea1.setText(a.presentar());   
        jSPGraficos.setViewportView(new PaintDibujo(a.size(),"d",a));
    }
    public void listaMetodos(){
        listaNodo.add("Inserta Inicio");
        listaNodo.add("Inserta Fin");
        listaNodo.add("Eliminar Inicio");
        listaNodo.add("Eliminar Fin");
        listaNodo.add("Inserta entre Nodos");
        listaNodo.add("Eliminar entre Nodos");
        for(int i=0;i<listaNodo.size();i++){
            itemOperaciones.addItem((String) listaNodo.get(i));
        } 
    }
    public void eliminar(){
        a.eliminarlista();
        jSPGraficos.setViewportView(new PaintDibujo(a.size(), "d", a));
    }
    public void Operacion(){
        if(itemOperaciones.getSelectedItem().equals("Eliminar Inicio")){
            a.eliminarInicio();
            jSPGraficos.setViewportView(new PaintDibujo(a.size(),txtnombre.getText(), a));
            
        }if(itemOperaciones.getSelectedItem().equals("Inserta Inicio")){
            Datos c=new Datos(txtnombre.getText());
            a.insertaInicio(c);
            limpiar();
            jSPGraficos.setViewportView(new PaintDibujo(a.size(), txtnombre.getText(), a));
            
        }if(itemOperaciones.getSelectedItem().equals("Inserta Fin")){
            agregarElementos();
        }if(itemOperaciones.getSelectedItem().equals("Eliminar Fin")){
            a.eliminaFin();
            jSPGraficos.setViewportView(new PaintDibujo(a.size(), "d", a));
        }if(itemOperaciones.getSelectedItem().equals("Inserta entre Nodos")){
            int b=Integer.parseInt(JOptionPane.showInputDialog("Por favor inserte la posicion que quiere insertar"));
            Datos c=new Datos(txtnombre.getText());
            a.insertaEntreNodos(c,b);
            limpiar();
            jSPGraficos.setViewportView(new PaintDibujo(a.size(), "d", a));
        }if(itemOperaciones.getSelectedItem().equals("Eliminar entre Nodos")){
            int b=Integer.parseInt(JOptionPane.showInputDialog("Por favor elija la posicion que desea eliminar"));
            a.eliminarEntreNodos(b);
            jSPGraficos.setViewportView(new PaintDibujo(a.size(), "d", a));
        }
    }
        public void elminalista(){
        a.eliminarlista();
        jSPGraficos.setViewportView(new PaintDibujo(a.size(), "d", a));
    }
        public void buscarElementos(){
        String mens=JOptionPane.showInputDialog("Ingrese la posicion del elemento que desea buscar: ");
        if(mens != null){
            int resp = Integer.parseInt(mens);  
            if(resp >=0 && resp <= a.size()){
         
            a.buscarNodoIndice(resp);
            JOptionPane.showMessageDialog(null, "El Valor de la posicion " + resp + " es:" + a.buscarNodoIndice(resp).getDato());
            }
            else
                JOptionPane.showMessageDialog(null, "Ingrese posicion correcta\n el tamaño de la lista es:" + a.size());
        }
        else{
            JOptionPane.showMessageDialog(null, "Ingrese posicion");
        }
    }
        public void modificar(){
        int pos=Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion del elemento que quiere remplazar"));
        if(pos <= a.size()){
        Datos nuevocliente=new Datos( txtnombre.getText());
        a.modificar(pos, nuevocliente);
        limpiar();
        jSPGraficos.setViewportView(new PaintDibujo(a.size(),"d", a));}
        else
            JOptionPane.showMessageDialog(null, "Ingrese posicion correcta\n el tamaño de la lista es:" + a.size());
    }
        public void limpiar(){
        txtnombre.setText(null);
    }        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jSPGraficos = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        txtnombre = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        itemOperaciones = new javax.swing.JComboBox<>();
        btnEliminarlista = new javax.swing.JButton();
        btnMostrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCalcular = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 36)); // NOI18N
        jLabel3.setText("Listas Simples");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, -1, -1));

        jSPGraficos.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jSPGraficos, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 590, 112));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 100, 280, 200));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, -1, -1));

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel1.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, -1, -1));

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel1.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));
        jPanel1.add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 113, -1));

        jLabel1.setText("Nombre:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 70, -1, -1));

        jLabel2.setText("Operaciones");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, -1, -1));

        jPanel1.add(itemOperaciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 60, 190, 24));

        btnEliminarlista.setText("Eliminar Lista");
        btnEliminarlista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarlistaActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminarlista, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, -1, -1));

        btnMostrar.setText("Mostrar");
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarActionPerformed(evt);
            }
        });
        jPanel1.add(btnMostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, -1, -1));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jPanel1.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, -1, -1));

        btnCalcular.setText("Aceptar");
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });
        jPanel1.add(btnCalcular, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 60, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 430));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarActionPerformed
        listasElementos();
    }//GEN-LAST:event_btnMostrarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        agregarElementos();
        JOptionPane.showMessageDialog(this, "Se agrego correctamente");
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarlistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarlistaActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarlistaActionPerformed

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        Operacion();
        JOptionPane.showMessageDialog(this, "La Operacion se realizo con exito");
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscarElementos();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        modificar();
    }//GEN-LAST:event_btnModificarActionPerformed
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
            java.util.logging.Logger.getLogger(VistaListaSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaListaSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaListaSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaListaSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaListaSimple().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnEliminarlista;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JComboBox<String> itemOperaciones;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jSPGraficos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField txtnombre;
    // End of variables declaration//GEN-END:variables
    }




