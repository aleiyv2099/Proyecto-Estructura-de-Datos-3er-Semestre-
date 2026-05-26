package Arbol;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Rectangle;
import javax.swing.JInternalFrame;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
public class viewTree extends javax.swing.JFrame {
    private ImplementacionArbol impArb = new ImplementacionArbol();
    int red = 35;
    int green = 61;
    int blue = 77;
    Color colorPersonalizado = new Color(red, green, blue);
    public viewTree() {
        initComponents();
        setLocationRelativeTo(null);
        this.initContent(false);        
    }    
    private void initContent(boolean enable) {
        this.InOrden.setVisible(enable);
        this.PostOrden.setVisible(enable);
        this.PreOrden.setVisible(enable);
        lblRecorridos.setVisible(enable);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgd = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        jInternalFrame2 = new javax.swing.JInternalFrame();
        txtdato = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        impresion = new javax.swing.JTextArea();
        btnInsert = new javax.swing.JPanel();
        lblNodo = new javax.swing.JLabel();
        lblRecorridos = new javax.swing.JLabel();
        PreOrden = new javax.swing.JPanel();
        lblPre = new javax.swing.JLabel();
        InOrden = new javax.swing.JPanel();
        lblIn = new javax.swing.JLabel();
        PostOrden = new javax.swing.JPanel();
        lblPost = new javax.swing.JLabel();
        lblNodo3 = new javax.swing.JLabel();
        lblMove = new javax.swing.JPanel();
        exit = new javax.swing.JPanel();
        lblexit = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        BtnNivel = new javax.swing.JButton();
        BtnLCI = new javax.swing.JButton();
        BtnLCE = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        BtnActualizar = new javax.swing.JButton();
        BtnBuscar = new javax.swing.JButton();
        BtnAVL = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        bgd.setBackground(new java.awt.Color(204, 255, 255));
        bgd.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bgd.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        bgd.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 140, 10));

        jDesktopPane1.setOpaque(false);

        jInternalFrame2.setIconifiable(true);
        jInternalFrame2.setMaximizable(true);
        jInternalFrame2.setResizable(true);
        jInternalFrame2.setEnabled(false);
        jInternalFrame2.setFocusCycleRoot(false);
        jInternalFrame2.setVisible(true);

        javax.swing.GroupLayout jInternalFrame2Layout = new javax.swing.GroupLayout(jInternalFrame2.getContentPane());
        jInternalFrame2.getContentPane().setLayout(jInternalFrame2Layout);
        jInternalFrame2Layout.setHorizontalGroup(
            jInternalFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 828, Short.MAX_VALUE)
        );
        jInternalFrame2Layout.setVerticalGroup(
            jInternalFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 424, Short.MAX_VALUE)
        );

        jDesktopPane1.add(jInternalFrame2);
        jInternalFrame2.setBounds(0, 0, 840, 460);

        bgd.add(jDesktopPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, 840, 460));

        txtdato.setFont(new java.awt.Font("Garamond", 0, 14)); // NOI18N
        txtdato.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtdato.setBorder(null);
        txtdato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdatoActionPerformed(evt);
            }
        });
        bgd.add(txtdato, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 60, 140, 50));

        jScrollPane1.setOpaque(false);

        impresion.setEditable(false);
        impresion.setColumns(20);
        impresion.setFont(new java.awt.Font("Garamond", 0, 12)); // NOI18N
        impresion.setRows(5);
        impresion.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Recorridos", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Garamond", 0, 14))); // NOI18N
        impresion.setOpaque(false);
        jScrollPane1.setViewportView(impresion);

        bgd.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 660, 130));

        btnInsert.setBackground(new java.awt.Color(255, 255, 255));
        btnInsert.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnInsert.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInsert.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnInsertMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnInsertMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnInsertMousePressed(evt);
            }
        });

        lblNodo.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblNodo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNodo.setText("Insertar");

        javax.swing.GroupLayout btnInsertLayout = new javax.swing.GroupLayout(btnInsert);
        btnInsert.setLayout(btnInsertLayout);
        btnInsertLayout.setHorizontalGroup(
            btnInsertLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnInsertLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNodo, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        btnInsertLayout.setVerticalGroup(
            btnInsertLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnInsertLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNodo, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bgd.add(btnInsert, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 120, 140, 60));

        lblRecorridos.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        lblRecorridos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRecorridos.setText("Recorridos");
        bgd.add(lblRecorridos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 180, 20));

        PreOrden.setBackground(new java.awt.Color(255, 255, 255));
        PreOrden.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PreOrden.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PreOrden.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PreOrdenMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PreOrdenMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                PreOrdenMousePressed(evt);
            }
        });

        lblPre.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblPre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPre.setText("PreOrden");

        javax.swing.GroupLayout PreOrdenLayout = new javax.swing.GroupLayout(PreOrden);
        PreOrden.setLayout(PreOrdenLayout);
        PreOrdenLayout.setHorizontalGroup(
            PreOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PreOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPre, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PreOrdenLayout.setVerticalGroup(
            PreOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PreOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPre, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bgd.add(PreOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 250, 140, -1));

        InOrden.setBackground(new java.awt.Color(255, 255, 255));
        InOrden.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        InOrden.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        InOrden.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                InOrdenMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                InOrdenMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                InOrdenMousePressed(evt);
            }
        });

        lblIn.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblIn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIn.setText("InOrden");

        javax.swing.GroupLayout InOrdenLayout = new javax.swing.GroupLayout(InOrden);
        InOrden.setLayout(InOrdenLayout);
        InOrdenLayout.setHorizontalGroup(
            InOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        InOrdenLayout.setVerticalGroup(
            InOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIn, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bgd.add(InOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 250, 140, -1));

        PostOrden.setBackground(new java.awt.Color(255, 255, 255));
        PostOrden.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PostOrden.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PostOrden.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PostOrdenMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PostOrdenMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                PostOrdenMousePressed(evt);
            }
        });

        lblPost.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblPost.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPost.setText("PostOrden");

        javax.swing.GroupLayout PostOrdenLayout = new javax.swing.GroupLayout(PostOrden);
        PostOrden.setLayout(PostOrdenLayout);
        PostOrdenLayout.setHorizontalGroup(
            PostOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PostOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPost, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PostOrdenLayout.setVerticalGroup(
            PostOrdenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PostOrdenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPost, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        bgd.add(PostOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 250, 140, -1));

        lblNodo3.setFont(new java.awt.Font("Garamond", 0, 16)); // NOI18N
        lblNodo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNodo3.setText("Ingrese un número");
        bgd.add(lblNodo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 180, 40));

        lblMove.setBackground(new java.awt.Color(35, 61, 77));
        lblMove.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                lblMoveMouseDragged(evt);
            }
        });
        lblMove.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblMoveMousePressed(evt);
            }
        });

        exit.setBackground(new java.awt.Color(35, 61, 77));
        exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exitMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                exitMousePressed(evt);
            }
        });

        lblexit.setFont(new java.awt.Font("Consolas", 0, 18)); // NOI18N
        lblexit.setForeground(new java.awt.Color(255, 255, 255));
        lblexit.setText("X");
        lblexit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblexitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblexitMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblexitMousePressed(evt);
            }
        });

        javax.swing.GroupLayout exitLayout = new javax.swing.GroupLayout(exit);
        exit.setLayout(exitLayout);
        exitLayout.setHorizontalGroup(
            exitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(exitLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblexit)
                .addContainerGap(12, Short.MAX_VALUE))
        );
        exitLayout.setVerticalGroup(
            exitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(exitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblexit)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Garamond", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Programa árbol");

        javax.swing.GroupLayout lblMoveLayout = new javax.swing.GroupLayout(lblMove);
        lblMove.setLayout(lblMoveLayout);
        lblMoveLayout.setHorizontalGroup(
            lblMoveLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblMoveLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 700, Short.MAX_VALUE)
                .addComponent(exit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        lblMoveLayout.setVerticalGroup(
            lblMoveLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblMoveLayout.createSequentialGroup()
                .addComponent(exit, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblMoveLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addContainerGap())
        );

        bgd.add(lblMove, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 890, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        bgd.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 590, -1, 320));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Wallpaper713x416.png"))); // NOI18N
        bgd.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 590, -1, 320));

        BtnNivel.setText("Nivel");
        BtnNivel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnNivelActionPerformed(evt);
            }
        });
        bgd.add(BtnNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, 140, 60));

        BtnLCI.setText("LCI");
        BtnLCI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLCIActionPerformed(evt);
            }
        });
        bgd.add(BtnLCI, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, 140, 20));

        BtnLCE.setText("LCE");
        BtnLCE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLCEActionPerformed(evt);
            }
        });
        bgd.add(BtnLCE, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 190, 140, 20));

        BtnEliminar.setText("Eliminar");
        BtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarActionPerformed(evt);
            }
        });
        bgd.add(BtnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 120, 140, 60));

        BtnActualizar.setText("Actualizar");
        BtnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnActualizarActionPerformed(evt);
            }
        });
        bgd.add(BtnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 120, 140, 60));

        BtnBuscar.setText("Buscar");
        BtnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBuscarActionPerformed(evt);
            }
        });
        bgd.add(BtnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 120, 140, 60));

        BtnAVL.setText("AVL");
        BtnAVL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAVLActionPerformed(evt);
            }
        });
        bgd.add(BtnAVL, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, 140, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bgd, javax.swing.GroupLayout.PREFERRED_SIZE, 890, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bgd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInsertMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInsertMouseEntered
        btnInsert.setBackground(colorPersonalizado);
        lblNodo.setForeground(Color.white);
    }//GEN-LAST:event_btnInsertMouseEntered

    private void btnInsertMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInsertMouseExited
        btnInsert.setBackground(Color.white);
        lblNodo.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnInsertMouseExited

    private void btnInsertMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInsertMousePressed
       try {
            int dato = Integer.parseInt(txtdato.getText());
            if (this.impArb.insert(dato)) {
                this.initContent(true);
                txtdato.setText("");
                complementos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo insertar el dato", "Intenta de nuevo...", 0);

        }        
    }//GEN-LAST:event_btnInsertMousePressed

    private void PreOrdenMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PreOrdenMouseEntered
        PreOrden.setBackground(colorPersonalizado);
        lblPre.setForeground(Color.white);
    }//GEN-LAST:event_PreOrdenMouseEntered

    private void PreOrdenMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PreOrdenMouseExited
        PreOrden.setBackground(Color.white);
        lblPre.setForeground(Color.black);
    }//GEN-LAST:event_PreOrdenMouseExited

    private void PreOrdenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PreOrdenMousePressed
        String recorrido = null;
        recorrido = this.impArb.preOrden();
        this.impresion.setText("");
        this.impresion.setText(recorrido);
    }//GEN-LAST:event_PreOrdenMousePressed

    private void InOrdenMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InOrdenMouseEntered
        InOrden.setBackground(colorPersonalizado);
        lblIn.setForeground(Color.white);
    }//GEN-LAST:event_InOrdenMouseEntered

    private void InOrdenMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InOrdenMouseExited
        InOrden.setBackground(Color.white);
        lblIn.setForeground(Color.BLACK);
    }//GEN-LAST:event_InOrdenMouseExited

    private void InOrdenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InOrdenMousePressed
        String recorrido = null;
        recorrido = this.impArb.inOrden();
        this.impresion.setText("");
        this.impresion.setText(recorrido);
    }//GEN-LAST:event_InOrdenMousePressed

    private void PostOrdenMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PostOrdenMouseEntered
        PostOrden.setBackground(colorPersonalizado);
        lblPost.setForeground(Color.white);
    }//GEN-LAST:event_PostOrdenMouseEntered

    private void PostOrdenMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PostOrdenMouseExited
        PostOrden.setBackground(Color.white);
        lblPost.setForeground(Color.BLACK);
    }//GEN-LAST:event_PostOrdenMouseExited

    private void PostOrdenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PostOrdenMousePressed
        String recorrido = null;
        recorrido = this.impArb.postOrden();
        this.impresion.setText("");
        this.impresion.setText(recorrido);
    }//GEN-LAST:event_PostOrdenMousePressed

    private void lblexitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblexitMouseEntered
        exit.setBackground(Color.red);
    }//GEN-LAST:event_lblexitMouseEntered

    private void lblexitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblexitMouseExited
        int red = 35;
        int green = 61;
        int blue = 77;
        Color colorPersonalizado = new Color(red, green, blue);
        exit.setBackground(colorPersonalizado);
    }//GEN-LAST:event_lblexitMouseExited

    private void lblexitMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblexitMousePressed
        dispose();
    }//GEN-LAST:event_lblexitMousePressed

    private void exitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exitMouseEntered
        exit.setBackground(Color.red);
    }//GEN-LAST:event_exitMouseEntered

    private void exitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exitMouseExited
        int red = 35;
        int green = 61;
        int blue = 77;
        Color colorPersonalizado = new Color(red, green, blue);
        exit.setBackground(colorPersonalizado);
    }//GEN-LAST:event_exitMouseExited

    private void exitMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exitMousePressed
        this.dispose();
    }//GEN-LAST:event_exitMousePressed

    private void lblMoveMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMoveMouseDragged

    }//GEN-LAST:event_lblMoveMouseDragged

    private void lblMoveMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMoveMousePressed

    }//GEN-LAST:event_lblMoveMousePressed

    private void txtdatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdatoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdatoActionPerformed

    private void BtnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBuscarActionPerformed
        try {
            int dato = Integer.parseInt(txtdato.getText());
            String resultado = this.impArb.buscar(dato);
            JOptionPane.showMessageDialog(null, resultado, "Resultado de búsqueda", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingrese un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BtnBuscarActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
    try {
        // Obtén el dato a eliminar desde un JTextField (ajusta según tu interfaz)
        int datoEliminar = Integer.parseInt(txtdato.getText());

        // Llama a la función eliminar y verifica si se eliminó correctamente
        boolean eliminado = this.impArb.eliminarNodo(datoEliminar);

        if (eliminado) {
            // Actualiza la interfaz o muestra un mensaje de éxito
            JOptionPane.showMessageDialog(null, "Nodo eliminado correctamente", "Eliminación exitosa", JOptionPane.INFORMATION_MESSAGE);
        } else {
            // Muestra un mensaje indicando que el nodo no fue encontrado
            JOptionPane.showMessageDialog(null, "No se encontró el nodo a eliminar", "Error de eliminación", JOptionPane.ERROR_MESSAGE);
        }
        complementos();
    } catch (NumberFormatException e) {
        // Manejo de error si el usuario ingresa un valor no numérico
        JOptionPane.showMessageDialog(null, "Ingrese un número válido", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnActualizarActionPerformed
     try {
        int datoAntiguo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato a actualizar"));
        int datoNuevo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el nuevo dato"));

        // Llama al método actualizar de la implementación del árbol
        if (impArb.actualizarNodo(datoAntiguo, datoNuevo)) {
            JOptionPane.showMessageDialog(null, "Nodo actualizado correctamente", "Actualización exitosa", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró el nodo a actualizar", "Error de actualización", JOptionPane.ERROR_MESSAGE);
        }

        complementos(); // Actualiza la interfaz gráfica
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Ingrese números válidos", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_BtnActualizarActionPerformed

    private void BtnNivelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnNivelActionPerformed
    try {
        // Llama al método obtenerAltura de la implementación del árbol
        int altura = impArb.obtenerAltura();

        // Muestra el resultado al usuario
        JOptionPane.showMessageDialog(null, "La altura del árbol es: " + altura, "Altura del árbol", JOptionPane.INFORMATION_MESSAGE);

        // Actualiza la interfaz gráfica si es necesario
        complementos();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al obtener la altura del árbol", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_BtnNivelActionPerformed

    private void BtnLCIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLCIActionPerformed
            // Lógica para el botón LCI
    int lci = impArb.obtenerLCI();
    JOptionPane.showMessageDialog(this, "Longitud de Camino Interno: " + lci);
 
    }//GEN-LAST:event_BtnLCIActionPerformed

    private void BtnLCEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLCEActionPerformed
    // Lógica para el botón LCE
    int lce = impArb.obtenerLCE();
    JOptionPane.showMessageDialog(this, "Longitud de Camino Externo: " + lce);
    }//GEN-LAST:event_BtnLCEActionPerformed

    private void BtnAVLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAVLActionPerformed
    try {
        // Llama al método ordenarAVL de la implementación del árbol
        // Este método debería realizar una operación de reordenamiento en lugar de agregar un nodo
        impArb.ordenarAVL();

        // Actualiza la interfaz gráfica si es necesario
        complementos();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al reordenar el árbol AVL", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_BtnAVLActionPerformed
    public void complementos(){
        this.repintarArbol();
    }
    private void repintarArbol() {
        this.jDesktopPane1.removeAll();
        Rectangle tamanio = this.jInternalFrame2.getBounds();
        this.jInternalFrame2 = null;
        this.jInternalFrame2 = new JInternalFrame("Gráfico del árbol", true);
        this.jDesktopPane1.add(this.jInternalFrame2, JLayeredPane.DEFAULT_LAYER);
        this.jInternalFrame2.setVisible(true);
        this.jInternalFrame2.setBounds(tamanio);
        this.jInternalFrame2.setEnabled(false);
        this.jInternalFrame2.add(this.impArb.getDibujo(), BorderLayout.CENTER);
    }
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new viewTree().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAVL;
    private javax.swing.JButton BtnActualizar;
    private javax.swing.JButton BtnBuscar;
    private javax.swing.JButton BtnEliminar;
    private javax.swing.JButton BtnLCE;
    private javax.swing.JButton BtnLCI;
    private javax.swing.JButton BtnNivel;
    private javax.swing.JPanel InOrden;
    private javax.swing.JPanel PostOrden;
    private javax.swing.JPanel PreOrden;
    private javax.swing.JPanel bgd;
    private javax.swing.JPanel btnInsert;
    private javax.swing.JPanel exit;
    private javax.swing.JTextArea impresion;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JInternalFrame jInternalFrame2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblIn;
    private javax.swing.JPanel lblMove;
    private javax.swing.JLabel lblNodo;
    private javax.swing.JLabel lblNodo3;
    private javax.swing.JLabel lblPost;
    private javax.swing.JLabel lblPre;
    private javax.swing.JLabel lblRecorridos;
    private javax.swing.JLabel lblexit;
    private javax.swing.JTextField txtdato;
    // End of variables declaration//GEN-END:variables
}




