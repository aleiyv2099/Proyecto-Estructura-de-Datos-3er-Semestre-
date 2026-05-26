package Colas;
import java.awt.Color;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
public class progCola extends javax.swing.JPanel {
    private Cola cola; 
    private DefaultTableModel tableModel;
    int red = 25;
    int green = 43;
    int blue = 53;
    Color colorPersonalizado = new Color(red, green, blue);   
    public progCola() {
        initComponents();
        cola = new Cola(10);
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
        Integer[] elementos = cola.getElementos();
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
        txtElemento = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        btnInst = new javax.swing.JPanel();
        lblNodo = new javax.swing.JLabel();
        btnEliminar = new javax.swing.JPanel();
        lblEliminar1 = new javax.swing.JLabel();
        btnNull = new javax.swing.JPanel();
        lblNull = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setPreferredSize(new java.awt.Dimension(710, 600));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        bg.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 490, 10));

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

        bg.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 210, 210, 200));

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
        bg.add(txtElemento, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 140, 110, 50));
        bg.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 190, 110, 10));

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
        lblNodo.setText("Encolar");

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

        bg.add(btnInst, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 130, 60));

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
        lblEliminar1.setText("Desencolar");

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

        bg.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 130, 60));

        btnNull.setBackground(new java.awt.Color(255, 255, 255));
        btnNull.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnNull.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNull.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnNullMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnNullMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnNullMousePressed(evt);
            }
        });

        lblNull.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblNull.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNull.setText("Estado");

        javax.swing.GroupLayout btnNullLayout = new javax.swing.GroupLayout(btnNull);
        btnNull.setLayout(btnNullLayout);
        btnNullLayout.setHorizontalGroup(
            btnNullLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNullLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNull, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnNullLayout.setVerticalGroup(
            btnNullLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNullLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNull, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bg.add(btnNull, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 430, 150, 60));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        bg.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 500, 420));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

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
            cola.encolarElemento(elemento);
            actualizarTabla();
            txtElemento.setText(""); 
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El contenido no es un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnInstMousePressed

    private void btnEliminarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseEntered
        btnEliminar.setBackground(colorPersonalizado);
        lblEliminar1.setForeground(Color.white);
    }//GEN-LAST:event_btnEliminarMouseEntered

    private void btnEliminarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseExited
        btnEliminar.setBackground(Color.white);
        lblEliminar1.setForeground(Color.black);
    }//GEN-LAST:event_btnEliminarMouseExited

    private void btnEliminarMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMousePressed
        cola.desencolarElemento();
        actualizarTabla();
    }//GEN-LAST:event_btnEliminarMousePressed

    private void btnNullMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNullMouseEntered
        btnNull.setBackground(colorPersonalizado);
        lblNull.setForeground(Color.white);
    }//GEN-LAST:event_btnNullMouseEntered

    private void btnNullMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNullMouseExited
        btnNull.setBackground(Color.white);
        lblNull.setForeground(Color.black);
    }//GEN-LAST:event_btnNullMouseExited

    private void btnNullMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNullMousePressed
        if (cola.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La cola está vacía No se puede desencolar ningún elemento..",
                "Cola Vacía", JOptionPane.YES_OPTION);
        } else if (cola.estaLlena()) {
            JOptionPane.showMessageDialog(null, "La cola está llena No se puede encolar más elementos.",
                "Cola Llena", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "La cola no está vacía ni llena.",
                "Cola en Estado Normal", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnNullMousePressed
          
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JPanel btnEliminar;
    private javax.swing.JPanel btnInst;
    private javax.swing.JPanel btnNull;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblEliminar1;
    private javax.swing.JLabel lblNodo;
    private javax.swing.JLabel lblNull;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JTable tblElementos;
    private javax.swing.JTextField txtElemento;
    // End of variables declaration//GEN-END:variables
    }



