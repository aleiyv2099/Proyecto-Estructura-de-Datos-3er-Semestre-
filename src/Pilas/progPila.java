package Pilas;
import java.awt.Color;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
public class progPila extends javax.swing.JPanel {
    private Pila pila;
    private DefaultTableModel tableModel;   
    int red = 25;
    int green = 43;
    int blue = 53;
    Color colorPersonalizado = new Color(red, green, blue);
    public progPila() {
        initComponents();
        initComponents();
        pila = new Pila(10);
        tblElementos.setBackground(Color.white);
        String[] colum = {"Elemento"};
        tableModel = new DefaultTableModel (colum, 0);
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tblElementos.getTableHeader().setDefaultRenderer(headerRenderer);        
        DefaultTableModel model = (DefaultTableModel) tblElementos.getModel();
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        tblElementos.setDefaultRenderer(Object.class, renderer);        
        tblElementos.setModel(tableModel);
    }    
    private void actualizarTabla() {
        tableModel.setRowCount(0);
        Integer[] elementos = pila.getElementos();
        for (Integer elemento : elementos) {
            tableModel.addRow(new Object[]{elemento});
        }

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        lblTitle1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblElementos = new javax.swing.JTable();
        btnInst = new javax.swing.JPanel();
        lblNodo = new javax.swing.JLabel();
        txtElemento = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        btnEliminar = new javax.swing.JPanel();
        lblEliminar1 = new javax.swing.JLabel();
        btnEst = new javax.swing.JPanel();
        lblEst = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setPreferredSize(new java.awt.Dimension(710, 600));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        bg.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 710, 10));

        lblTitle1.setFont(new java.awt.Font("Garamond", 1, 24)); // NOI18N
        lblTitle1.setText("Programa");
        bg.add(lblTitle1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        tblElementos.setFont(new java.awt.Font("Garamond", 0, 20)); // NOI18N
        tblElementos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tblElementos.setToolTipText("");
        jScrollPane1.setViewportView(tblElementos);

        bg.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 210, 200));

        btnInst.setBackground(new java.awt.Color(255, 255, 255));
        btnInst.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnInst.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInst.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnInstMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnInstMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnInstMousePressed(evt);
            }
        });

        lblNodo.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblNodo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNodo.setText("Apilar");

        javax.swing.GroupLayout btnInstLayout = new javax.swing.GroupLayout(btnInst);
        btnInst.setLayout(btnInstLayout);
        btnInstLayout.setHorizontalGroup(
            btnInstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnInstLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNodo, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnInstLayout.setVerticalGroup(
            btnInstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnInstLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNodo, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bg.add(btnInst, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 130, 60));

        txtElemento.setFont(new java.awt.Font("Garamond", 0, 14)); // NOI18N
        txtElemento.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtElemento.setBorder(null);
        txtElemento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtElementoActionPerformed(evt);
            }
        });
        txtElemento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtElementoKeyTyped(evt);
            }
        });
        bg.add(txtElemento, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 70, 110, 50));
        bg.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, 110, 10));

        btnEliminar.setBackground(new java.awt.Color(255, 255, 255));
        btnEliminar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEliminarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEliminarMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnEliminarMousePressed(evt);
            }
        });

        lblEliminar1.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblEliminar1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEliminar1.setText("Desapilar");

        javax.swing.GroupLayout btnEliminarLayout = new javax.swing.GroupLayout(btnEliminar);
        btnEliminar.setLayout(btnEliminarLayout);
        btnEliminarLayout.setHorizontalGroup(
            btnEliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnEliminarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEliminar1, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnEliminarLayout.setVerticalGroup(
            btnEliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnEliminarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEliminar1, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bg.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 130, 60));

        btnEst.setBackground(new java.awt.Color(255, 255, 255));
        btnEst.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEst.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEst.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEstMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEstMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnEstMousePressed(evt);
            }
        });

        lblEst.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblEst.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEst.setText("Estado");

        javax.swing.GroupLayout btnEstLayout = new javax.swing.GroupLayout(btnEst);
        btnEst.setLayout(btnEstLayout);
        btnEstLayout.setHorizontalGroup(
            btnEstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnEstLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEst, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnEstLayout.setVerticalGroup(
            btnEstLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnEstLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEst, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bg.add(btnEst, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 360, 150, 60));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        bg.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 500, 420));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bg, javax.swing.GroupLayout.PREFERRED_SIZE, 683, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 37, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnInstMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInstMouseEntered
        btnInst.setBackground(colorPersonalizado);
        lblNodo.setForeground(Color.white);
    }//GEN-LAST:event_btnInstMouseEntered

    private void btnInstMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInstMouseExited
        btnInst.setBackground(Color.white);
        lblNodo.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnInstMouseExited

    private void btnInstMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInstMousePressed
        String contenido = txtElemento.getText();
        if(contenido.isEmpty()){
            JOptionPane.showMessageDialog(this, "El campo está vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int elemento = Integer.parseInt(contenido);
            pila.insertarElemento(elemento);
            actualizarTabla();
            txtElemento.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El contenido no es un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnInstMousePressed

    private void txtElementoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtElementoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtElementoActionPerformed

    private void txtElementoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtElementoKeyTyped
        Character c = evt.getKeyChar();

        boolean valido = true;
        if (!Character.isDigit(c) && c != KeyEvent.VK_SPACE) {
            valido = false;
        }
        if (txtElemento.getText().length() > 9) {
            valido = false;
        }
        if (!valido) {
            evt.consume();
        }
    }//GEN-LAST:event_txtElementoKeyTyped

    private void btnEliminarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseEntered
        btnEliminar.setBackground(colorPersonalizado);
        lblEliminar1.setForeground(Color.white);
    }//GEN-LAST:event_btnEliminarMouseEntered

    private void btnEliminarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseExited
        btnEliminar.setBackground(Color.white);
        lblEliminar1.setForeground(Color.black);
    }//GEN-LAST:event_btnEliminarMouseExited

    private void btnEliminarMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMousePressed
        pila.eliminarElemento();
        actualizarTabla();
    }//GEN-LAST:event_btnEliminarMousePressed

    private void btnEstMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEstMouseEntered
        btnEst.setBackground(colorPersonalizado);
        lblEst.setForeground(Color.white);
    }//GEN-LAST:event_btnEstMouseEntered

    private void btnEstMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEstMouseExited
        btnEst.setBackground(Color.white);
        lblEst.setForeground(Color.black);
    }//GEN-LAST:event_btnEstMouseExited

    private void btnEstMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEstMousePressed
        if (pila.estaVacia()==true) {
            JOptionPane.showMessageDialog(null, "La pila está vacía No se puede desapilar ningún elemento..",
                "Pila Vacía", JOptionPane.YES_OPTION);
        } else if (pila.estaLlena()) {
            JOptionPane.showMessageDialog(null, "La Pila está llena No se puede apilar más elementos.",
                "Pila Llena", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "La pila no está vacía ni llena.",
                "Pila en Estado Normal", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnEstMousePressed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JPanel btnEliminar;
    private javax.swing.JPanel btnEst;
    private javax.swing.JPanel btnInst;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblEliminar1;
    private javax.swing.JLabel lblEst;
    private javax.swing.JLabel lblNodo;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JTable tblElementos;
    private javax.swing.JTextField txtElemento;
    // End of variables declaration//GEN-END:variables
    }
