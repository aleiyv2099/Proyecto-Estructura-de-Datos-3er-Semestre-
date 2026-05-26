package Inicio;
import Arbol.*;
import Arreglos.*;
import Busqueda.*;
import Colas.*;
import Listas.ListasCirculares.*;
import Listas.ListasDobles.*;
import Listas.ListasSimples.*;
import Ordenamiento.*;
import Pilas.*;
import Recursividad.*;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
public class MenuProyecto extends javax.swing.JFrame {

    public MenuProyecto() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        content = new javax.swing.JPanel();
        iconBckground = new javax.swing.JLabel();
        MenuProyecto = new javax.swing.JMenuBar();
        MnuItems = new javax.swing.JMenu();
        MnuArreglo = new javax.swing.JMenu();
        MnuItemArregloExp = new javax.swing.JMenuItem();
        MnuItemAlgArrg = new javax.swing.JMenuItem();
        MnuItemPEArrg = new javax.swing.JMenuItem();
        MnuItemDescArrg = new javax.swing.JMenuItem();
        MnuItemProgArrg = new javax.swing.JMenuItem();
        MnuRecursividad = new javax.swing.JMenu();
        BtnQueEsRecursividad = new javax.swing.JMenuItem();
        BtnAlgRecursividad = new javax.swing.JMenuItem();
        BtnDescProgRecur = new javax.swing.JMenuItem();
        BtnProgRecursividad = new javax.swing.JMenuItem();
        MnuItemQueIteracion = new javax.swing.JMenuItem();
        MnuItemPEIterRecur = new javax.swing.JMenuItem();
        MnuItemExpIter = new javax.swing.JMenuItem();
        MnuItemProgIter = new javax.swing.JMenuItem();
        MnuOrdenamiento = new javax.swing.JMenu();
        BtnQueOrdenamiento = new javax.swing.JMenuItem();
        BtnAlgOrdenamiento = new javax.swing.JMenuItem();
        BtnPEOrdenamiento = new javax.swing.JMenuItem();
        BtnDescProgOrd = new javax.swing.JMenuItem();
        BtnProgOrdenamiento = new javax.swing.JMenuItem();
        MnuBusqueda = new javax.swing.JMenu();
        BtnQueBusqueda = new javax.swing.JMenuItem();
        BtnAlgBusqueda = new javax.swing.JMenuItem();
        BtnPEBusqueda = new javax.swing.JMenuItem();
        BtnDescProgBusq = new javax.swing.JMenuItem();
        BtnProgBusqueda = new javax.swing.JMenuItem();
        Mnu2doParcial = new javax.swing.JMenu();
        MnuListas = new javax.swing.JMenu();
        MnuListSimp = new javax.swing.JMenu();
        btnDescListSimp = new javax.swing.JMenuItem();
        btnAlgListSimp = new javax.swing.JMenuItem();
        btnPEListSimp = new javax.swing.JMenuItem();
        btnDescProgListSimp = new javax.swing.JMenuItem();
        btnProgListSimp = new javax.swing.JMenuItem();
        MnuListDob = new javax.swing.JMenu();
        btnDescListDob = new javax.swing.JMenuItem();
        btnAlgListDob = new javax.swing.JMenuItem();
        btnPEListDob = new javax.swing.JMenuItem();
        btnDescProgListDob = new javax.swing.JMenuItem();
        btnProgListDob = new javax.swing.JMenuItem();
        MnuListCirc = new javax.swing.JMenu();
        btnDescListCirc = new javax.swing.JMenuItem();
        btnAlgListCirc = new javax.swing.JMenuItem();
        btnPEListCirc = new javax.swing.JMenuItem();
        btnDescProgListCirc = new javax.swing.JMenuItem();
        btnProgListCirc = new javax.swing.JMenuItem();
        MnuPilas = new javax.swing.JMenu();
        btnDescPilas = new javax.swing.JMenuItem();
        btnProgPilas = new javax.swing.JMenuItem();
        btnDescProgPilas = new javax.swing.JMenuItem();
        btnPEPilas = new javax.swing.JMenuItem();
        btnAlgPilas = new javax.swing.JMenuItem();
        MnuColas = new javax.swing.JMenu();
        btnDescColas = new javax.swing.JMenuItem();
        btnProgColas = new javax.swing.JMenuItem();
        btnDescProgColas = new javax.swing.JMenuItem();
        btnPEColas = new javax.swing.JMenuItem();
        btnAlgColas = new javax.swing.JMenuItem();
        MnuArbol = new javax.swing.JMenu();
        btnDescArbol = new javax.swing.JMenuItem();
        btnDescProgArbol = new javax.swing.JMenuItem();
        btnPEArbol = new javax.swing.JMenuItem();
        btnAlgArbol = new javax.swing.JMenuItem();
        btnProgArbol = new javax.swing.JMenuItem();
        MnCerrar = new javax.swing.JMenu();
        mnitCerrar = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        iconBckground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaperinciiomenu500x500_1.jpg"))); // NOI18N

        javax.swing.GroupLayout contentLayout = new javax.swing.GroupLayout(content);
        content.setLayout(contentLayout);
        contentLayout.setHorizontalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
            .addGroup(contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(contentLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(iconBckground)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        contentLayout.setVerticalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
            .addGroup(contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(contentLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(iconBckground)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        MnuItems.setText("Proyecto ");

        MnuArreglo.setText("Arreglo");

        MnuItemArregloExp.setText("¿Qué es un arreglo?");
        MnuItemArregloExp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemArregloExpActionPerformed(evt);
            }
        });
        MnuArreglo.add(MnuItemArregloExp);

        MnuItemAlgArrg.setText("Algoritmo Arreglos");
        MnuItemAlgArrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemAlgArrgActionPerformed(evt);
            }
        });
        MnuArreglo.add(MnuItemAlgArrg);

        MnuItemPEArrg.setText("Prueba de escritorio");
        MnuItemPEArrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemPEArrgActionPerformed(evt);
            }
        });
        MnuArreglo.add(MnuItemPEArrg);

        MnuItemDescArrg.setText("Descripcion del programa");
        MnuItemDescArrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemDescArrgActionPerformed(evt);
            }
        });
        MnuArreglo.add(MnuItemDescArrg);

        MnuItemProgArrg.setText("Programa");
        MnuItemProgArrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemProgArrgActionPerformed(evt);
            }
        });
        MnuArreglo.add(MnuItemProgArrg);

        MnuItems.add(MnuArreglo);

        MnuRecursividad.setText("Recursividad e iteración");

        BtnQueEsRecursividad.setText("¿Qué es Recursividad?");
        BtnQueEsRecursividad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnQueEsRecursividadActionPerformed(evt);
            }
        });
        MnuRecursividad.add(BtnQueEsRecursividad);

        BtnAlgRecursividad.setText("Algoritmo Recursividad e Iteración");
        BtnAlgRecursividad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlgRecursividadActionPerformed(evt);
            }
        });
        MnuRecursividad.add(BtnAlgRecursividad);

        BtnDescProgRecur.setText("Descripcion del programa de Recursividad");
        BtnDescProgRecur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDescProgRecurActionPerformed(evt);
            }
        });
        MnuRecursividad.add(BtnDescProgRecur);

        BtnProgRecursividad.setText("Programa Recursividad");
        BtnProgRecursividad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProgRecursividadActionPerformed(evt);
            }
        });
        MnuRecursividad.add(BtnProgRecursividad);

        MnuItemQueIteracion.setText("¿Qué es Iteración?");
        MnuItemQueIteracion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemQueIteracionActionPerformed(evt);
            }
        });
        MnuRecursividad.add(MnuItemQueIteracion);

        MnuItemPEIterRecur.setText("Prueba de escritorio Recursión e iteración");
        MnuItemPEIterRecur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemPEIterRecurActionPerformed(evt);
            }
        });
        MnuRecursividad.add(MnuItemPEIterRecur);

        MnuItemExpIter.setText("Descripción del programa de Iteración");
        MnuItemExpIter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemExpIterActionPerformed(evt);
            }
        });
        MnuRecursividad.add(MnuItemExpIter);

        MnuItemProgIter.setText("Programa Iteración");
        MnuItemProgIter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnuItemProgIterActionPerformed(evt);
            }
        });
        MnuRecursividad.add(MnuItemProgIter);

        MnuItems.add(MnuRecursividad);

        MnuOrdenamiento.setText("Ordenamiento");

        BtnQueOrdenamiento.setText("¿Qué es ordenamiento?");
        BtnQueOrdenamiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnQueOrdenamientoActionPerformed(evt);
            }
        });
        MnuOrdenamiento.add(BtnQueOrdenamiento);

        BtnAlgOrdenamiento.setText("Algoritmo Ordenamiento");
        BtnAlgOrdenamiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlgOrdenamientoActionPerformed(evt);
            }
        });
        MnuOrdenamiento.add(BtnAlgOrdenamiento);

        BtnPEOrdenamiento.setText("Prueba de escritorio");
        BtnPEOrdenamiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPEOrdenamientoActionPerformed(evt);
            }
        });
        MnuOrdenamiento.add(BtnPEOrdenamiento);

        BtnDescProgOrd.setText("Descripcion del programa");
        BtnDescProgOrd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDescProgOrdActionPerformed(evt);
            }
        });
        MnuOrdenamiento.add(BtnDescProgOrd);

        BtnProgOrdenamiento.setText("Programa");
        BtnProgOrdenamiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProgOrdenamientoActionPerformed(evt);
            }
        });
        MnuOrdenamiento.add(BtnProgOrdenamiento);

        MnuItems.add(MnuOrdenamiento);

        MnuBusqueda.setText("Busqueda");

        BtnQueBusqueda.setText("¿Qué es Busqueda?");
        BtnQueBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnQueBusquedaActionPerformed(evt);
            }
        });
        MnuBusqueda.add(BtnQueBusqueda);

        BtnAlgBusqueda.setText("Algoritmo Busqueda");
        BtnAlgBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlgBusquedaActionPerformed(evt);
            }
        });
        MnuBusqueda.add(BtnAlgBusqueda);

        BtnPEBusqueda.setText("Prueba de escritorio");
        BtnPEBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPEBusquedaActionPerformed(evt);
            }
        });
        MnuBusqueda.add(BtnPEBusqueda);

        BtnDescProgBusq.setText("Descripcion del programa");
        BtnDescProgBusq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDescProgBusqActionPerformed(evt);
            }
        });
        MnuBusqueda.add(BtnDescProgBusq);

        BtnProgBusqueda.setText("Programa");
        BtnProgBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProgBusquedaActionPerformed(evt);
            }
        });
        MnuBusqueda.add(BtnProgBusqueda);

        MnuItems.add(MnuBusqueda);

        Mnu2doParcial.setText("2do Parcial");

        MnuListas.setText("Listas");

        MnuListSimp.setText("Listas Simples");

        btnDescListSimp.setText("¿Que son Listas Simples?");
        btnDescListSimp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescListSimpActionPerformed(evt);
            }
        });
        MnuListSimp.add(btnDescListSimp);

        btnAlgListSimp.setText("Algoritmo Listas Simple");
        btnAlgListSimp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgListSimpActionPerformed(evt);
            }
        });
        MnuListSimp.add(btnAlgListSimp);

        btnPEListSimp.setText("Prueba de escritorio");
        btnPEListSimp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEListSimpActionPerformed(evt);
            }
        });
        MnuListSimp.add(btnPEListSimp);

        btnDescProgListSimp.setText("Descripcion programa");
        btnDescProgListSimp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgListSimpActionPerformed(evt);
            }
        });
        MnuListSimp.add(btnDescProgListSimp);

        btnProgListSimp.setText("Programa");
        btnProgListSimp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgListSimpActionPerformed(evt);
            }
        });
        MnuListSimp.add(btnProgListSimp);

        MnuListas.add(MnuListSimp);

        MnuListDob.setText("Listas Dobles");

        btnDescListDob.setText("¿Que son Listas Dobles?");
        btnDescListDob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescListDobActionPerformed(evt);
            }
        });
        MnuListDob.add(btnDescListDob);

        btnAlgListDob.setText("Algoritmo Listas Dobles");
        btnAlgListDob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgListDobActionPerformed(evt);
            }
        });
        MnuListDob.add(btnAlgListDob);

        btnPEListDob.setText("Prueba de escritorio");
        btnPEListDob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEListDobActionPerformed(evt);
            }
        });
        MnuListDob.add(btnPEListDob);

        btnDescProgListDob.setText("Descripcion programa");
        btnDescProgListDob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgListDobActionPerformed(evt);
            }
        });
        MnuListDob.add(btnDescProgListDob);

        btnProgListDob.setText("Programa");
        btnProgListDob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgListDobActionPerformed(evt);
            }
        });
        MnuListDob.add(btnProgListDob);

        MnuListas.add(MnuListDob);

        MnuListCirc.setText("Listas Circulares");

        btnDescListCirc.setText("¿Que son Listas Circulares?");
        btnDescListCirc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescListCircActionPerformed(evt);
            }
        });
        MnuListCirc.add(btnDescListCirc);

        btnAlgListCirc.setText("Algoritmos Listas Circulares");
        btnAlgListCirc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgListCircActionPerformed(evt);
            }
        });
        MnuListCirc.add(btnAlgListCirc);

        btnPEListCirc.setText("Prueba de escritorio");
        btnPEListCirc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEListCircActionPerformed(evt);
            }
        });
        MnuListCirc.add(btnPEListCirc);

        btnDescProgListCirc.setText("Descripcion programa");
        btnDescProgListCirc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgListCircActionPerformed(evt);
            }
        });
        MnuListCirc.add(btnDescProgListCirc);

        btnProgListCirc.setText("Programa");
        btnProgListCirc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgListCircActionPerformed(evt);
            }
        });
        MnuListCirc.add(btnProgListCirc);

        MnuListas.add(MnuListCirc);

        Mnu2doParcial.add(MnuListas);

        MnuPilas.setText("Pilas");

        btnDescPilas.setText("¿Que son Pilas?");
        btnDescPilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescPilasActionPerformed(evt);
            }
        });
        MnuPilas.add(btnDescPilas);

        btnProgPilas.setText("Programa");
        btnProgPilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgPilasActionPerformed(evt);
            }
        });
        MnuPilas.add(btnProgPilas);

        btnDescProgPilas.setText("Descripcion programa");
        btnDescProgPilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgPilasActionPerformed(evt);
            }
        });
        MnuPilas.add(btnDescProgPilas);

        btnPEPilas.setText("Prueba de escritorio");
        btnPEPilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEPilasActionPerformed(evt);
            }
        });
        MnuPilas.add(btnPEPilas);

        btnAlgPilas.setText("Algoritmo Listas Simple");
        btnAlgPilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgPilasActionPerformed(evt);
            }
        });
        MnuPilas.add(btnAlgPilas);

        Mnu2doParcial.add(MnuPilas);

        MnuColas.setText("Colas");

        btnDescColas.setText("¿Que son Colas?");
        btnDescColas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescColasActionPerformed(evt);
            }
        });
        MnuColas.add(btnDescColas);

        btnProgColas.setText("Programa");
        btnProgColas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgColasActionPerformed(evt);
            }
        });
        MnuColas.add(btnProgColas);

        btnDescProgColas.setText("Descripcion programa");
        btnDescProgColas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgColasActionPerformed(evt);
            }
        });
        MnuColas.add(btnDescProgColas);

        btnPEColas.setText("Prueba de escritorio");
        btnPEColas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEColasActionPerformed(evt);
            }
        });
        MnuColas.add(btnPEColas);

        btnAlgColas.setText("Algoritmos Cola");
        btnAlgColas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgColasActionPerformed(evt);
            }
        });
        MnuColas.add(btnAlgColas);

        Mnu2doParcial.add(MnuColas);

        MnuArbol.setText("Arbol");

        btnDescArbol.setText("¿Que son Arboles?");
        btnDescArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescArbolActionPerformed(evt);
            }
        });
        MnuArbol.add(btnDescArbol);

        btnDescProgArbol.setText("Descripcion programa");
        btnDescProgArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescProgArbolActionPerformed(evt);
            }
        });
        MnuArbol.add(btnDescProgArbol);

        btnPEArbol.setText("Prueba de escritorio");
        btnPEArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPEArbolActionPerformed(evt);
            }
        });
        MnuArbol.add(btnPEArbol);

        btnAlgArbol.setText("Algoritmo Arbol");
        btnAlgArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlgArbolActionPerformed(evt);
            }
        });
        MnuArbol.add(btnAlgArbol);

        btnProgArbol.setText("Programa");
        btnProgArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgArbolActionPerformed(evt);
            }
        });
        MnuArbol.add(btnProgArbol);

        Mnu2doParcial.add(MnuArbol);

        MnuItems.add(Mnu2doParcial);

        MenuProyecto.add(MnuItems);

        MnCerrar.setText("Cerrar Sesion");
        MnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCerrarActionPerformed(evt);
            }
        });

        mnitCerrar.setText("Cerrar Sesión");
        mnitCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitCerrarActionPerformed(evt);
            }
        });
        MnCerrar.add(mnitCerrar);

        MenuProyecto.add(MnCerrar);

        setJMenuBar(MenuProyecto);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(content, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(content, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MnuItemArregloExpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemArregloExpActionPerformed
        JPanelArreglo ExpArrg = new JPanelArreglo();
        ExpArrg.setSize(500,500); 
        ExpArrg.setLocation(0,0);
        
        content.removeAll();
        content.add(ExpArrg, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemArregloExpActionPerformed

    private void MnuItemAlgArrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemAlgArrgActionPerformed
        JPanelArrgAlg Algoritmo = new JPanelArrgAlg();
        Algoritmo.setSize(500,500); 
        Algoritmo.setLocation(0,0);
        
        content.removeAll();
        content.add(Algoritmo, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemAlgArrgActionPerformed

    private void MnuItemProgArrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemProgArrgActionPerformed
       try {
        // Mostrar un JOptionPane para obtener el tamaño del arreglo
        String tamanoArregloStr = JOptionPane.showInputDialog("Ingrese el tamaño del arreglo:");
        int tamanoArreglo = Integer.parseInt(tamanoArregloStr);

        // Crear el JFrameProgramaArreglos con el tamaño del arreglo
        JFrameProgramaArreglos programaArreglosFrame = new JFrameProgramaArreglos(tamanoArreglo,"Arreglos");

        // Hacer visible el JFrame
        programaArreglosFrame.setVisible(true);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido como tamaño del arreglo.");
    }
    }//GEN-LAST:event_MnuItemProgArrgActionPerformed

    private void BtnQueEsRecursividadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnQueEsRecursividadActionPerformed
        JPanelRecursividad Recursividad = new JPanelRecursividad();
        Recursividad.setSize(500,500); 
        Recursividad.setLocation(0,0);
        
        content.removeAll();
        content.add(Recursividad, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnQueEsRecursividadActionPerformed

    private void BtnAlgRecursividadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlgRecursividadActionPerformed
        JPanelRecurIterAlg AlgoritmoRecIter = new JPanelRecurIterAlg();
        AlgoritmoRecIter.setSize(500,500); 
        AlgoritmoRecIter.setLocation(0,0);
        
        content.removeAll();
        content.add(AlgoritmoRecIter, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnAlgRecursividadActionPerformed

    private void BtnQueOrdenamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnQueOrdenamientoActionPerformed
        JPanelOrdenamiento Ordenamiento = new JPanelOrdenamiento();
        Ordenamiento.setSize(500,500); 
        Ordenamiento.setLocation(0,0);
        
        content.removeAll();
        content.add(Ordenamiento, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnQueOrdenamientoActionPerformed

    private void BtnAlgOrdenamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlgOrdenamientoActionPerformed
        JPanelAlgOrdenamiento AlgoritmoOrd = new JPanelAlgOrdenamiento();
        AlgoritmoOrd.setSize(500,500); 
        AlgoritmoOrd.setLocation(0,0);
        
        content.removeAll();
        content.add(AlgoritmoOrd , BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnAlgOrdenamientoActionPerformed

    private void BtnQueBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnQueBusquedaActionPerformed
        JPanelBusqueda Busqueda = new JPanelBusqueda();
        Busqueda.setSize(500,500); 
        Busqueda.setLocation(0,0);
        
        content.removeAll();
        content.add(Busqueda , BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnQueBusquedaActionPerformed

    private void BtnAlgBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlgBusquedaActionPerformed
        JPanelAlgBusqueda AlgBusqueda = new JPanelAlgBusqueda();
        AlgBusqueda.setSize(500,500); 
        AlgBusqueda.setLocation(0,0);
        
        content.removeAll();
        content.add(AlgBusqueda, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnAlgBusquedaActionPerformed

    private void MnuItemDescArrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemDescArrgActionPerformed
        JPanelExpProgramaListasSimp ExpProgramaListasSimp = new JPanelExpProgramaListasSimp();
        ExpProgramaListasSimp.setSize(500,500); 
        ExpProgramaListasSimp.setLocation(0,0);
        this.setVisible(true);
        content.removeAll();
        content.add(ExpProgramaListasSimp, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemDescArrgActionPerformed

    private void BtnProgRecursividadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProgRecursividadActionPerformed
        JFrameProgRecursividad RecursividadPrograma = new JFrameProgRecursividad("Recursividad");
        RecursividadPrograma.setVisible(true);
    }//GEN-LAST:event_BtnProgRecursividadActionPerformed

    private void BtnDescProgRecurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDescProgRecurActionPerformed
        JPanelDescProgRec ExplicacionRecursivo = new JPanelDescProgRec();
        this.setVisible(true);
        ExplicacionRecursivo.setSize(500,500); 
        ExplicacionRecursivo.setLocation(0,0);
        content.removeAll();
        content.add( ExplicacionRecursivo, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnDescProgRecurActionPerformed

    private void MnuItemQueIteracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemQueIteracionActionPerformed
        JPanelIteracion Iteracion = new JPanelIteracion();
        this.setVisible(true);
        Iteracion.setSize(500,500); 
        Iteracion.setLocation(0,0);
        content.removeAll();
        content.add( Iteracion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemQueIteracionActionPerformed

    private void MnuItemProgIterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemProgIterActionPerformed
        
        JFrameProgIteracion progIteracionFrame = new JFrameProgIteracion();
        progIteracionFrame.setVisible(true);

        
    }//GEN-LAST:event_MnuItemProgIterActionPerformed

    private void BtnProgOrdenamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProgOrdenamientoActionPerformed
          try {
        // Solicitar el tamaño del arreglo al usuario
        int tamanoArreglo = solicitarTamanoArreglo();

        // Crear el JFrameProgOrdenamiento con el tamaño del arreglo
        JFrameProgOrdenamiento progOrdenamientoFrame = new JFrameProgOrdenamiento(tamanoArreglo);

        // Hacer visible el JFrame
        progOrdenamientoFrame.setVisible(true);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido como tamaño del arreglo.");
    }
          
    }//GEN-LAST:event_BtnProgOrdenamientoActionPerformed

    private void MnuItemExpIterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemExpIterActionPerformed
        JPanelDescProgIter ExpProgIteracion = new JPanelDescProgIter();
        this.setVisible(true);
        ExpProgIteracion.setSize(500,500); 
        ExpProgIteracion.setLocation(0,0);
        content.removeAll();
        content.add( ExpProgIteracion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemExpIterActionPerformed

    private void BtnDescProgOrdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDescProgOrdActionPerformed
        JPanelExpProgOrdenamiento ExpProgOrdenamiento = new JPanelExpProgOrdenamiento();
        this.setVisible(true);
        ExpProgOrdenamiento.setSize(500,500); 
        ExpProgOrdenamiento.setLocation(0,0);
        content.removeAll();
        content.add( ExpProgOrdenamiento, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnDescProgOrdActionPerformed

    private void BtnProgBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProgBusquedaActionPerformed
            try {
        // Solicitar el tamaño del arreglo al usuario
        int tamanoArreglo = solicitarTamanoArreglo();

        // Crear la instancia de ProgramaBusqueda con el tamaño del arreglo
        ProgramaBusqueda programaBusquedaFrame = new ProgramaBusqueda(tamanoArreglo);

        // Hacer visible el JFrame
        programaBusquedaFrame.setVisible(true);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido como tamaño del arreglo.");
    }
    }//GEN-LAST:event_BtnProgBusquedaActionPerformed

    private void BtnDescProgBusqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDescProgBusqActionPerformed
        JPanelDescProgBusqueda Explicacion = new JPanelDescProgBusqueda();
        this.setVisible(true);
        Explicacion.setSize(500,500); 
        Explicacion.setLocation(0,0);
        content.removeAll();
        content.add( Explicacion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnDescProgBusqActionPerformed

    private void MnuItemPEArrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemPEArrgActionPerformed
        JPanelPEArreglox PruebaEscritorio = new JPanelPEArreglox();
        this.setVisible(true);
        PruebaEscritorio.setSize(500,500); 
        PruebaEscritorio.setLocation(0,0);
        content.removeAll();
        content.add( PruebaEscritorio, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemPEArrgActionPerformed

    private void MnuItemPEIterRecurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnuItemPEIterRecurActionPerformed
        JPanelPEIterRecur PruebaEscritorio = new JPanelPEIterRecur();
        this.setVisible(true);
        PruebaEscritorio.setSize(500,500); 
        PruebaEscritorio.setLocation(0,0);
        content.removeAll();
        content.add( PruebaEscritorio, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_MnuItemPEIterRecurActionPerformed

    private void BtnPEOrdenamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPEOrdenamientoActionPerformed
        JPanelPEOrdenamiento PruebaEscritorio = new JPanelPEOrdenamiento();
        this.setVisible(true);
        PruebaEscritorio.setSize(500,500); 
        PruebaEscritorio.setLocation(0,0);
        content.removeAll();
        content.add( PruebaEscritorio, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnPEOrdenamientoActionPerformed

    private void BtnPEBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPEBusquedaActionPerformed
        JPanelPEBusqueda PruebaEscritorio = new JPanelPEBusqueda();
        this.setVisible(true);
        PruebaEscritorio.setSize(500,500); 
        PruebaEscritorio.setLocation(0,0);
        content.removeAll();
        content.add( PruebaEscritorio, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_BtnPEBusquedaActionPerformed

    private void MnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCerrarActionPerformed
       
    }//GEN-LAST:event_MnCerrarActionPerformed

    private void mnitCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitCerrarActionPerformed
        IniciodeSesionbonito n1 = new IniciodeSesionbonito();
        n1.setVisible(true);
        dispose();
    }//GEN-LAST:event_mnitCerrarActionPerformed

    private void btnDescListSimpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescListSimpActionPerformed
        JPanelListasSimples ListSimp = new JPanelListasSimples();
        this.setVisible(true);
        ListSimp.setSize(500,500); 
        ListSimp.setLocation(0,0);
        content.removeAll();
        content.add( ListSimp, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescListSimpActionPerformed

    private void btnProgListSimpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgListSimpActionPerformed
        VistaListaSimple ListaSimple = new VistaListaSimple();
        ListaSimple.setVisible(true);
    }//GEN-LAST:event_btnProgListSimpActionPerformed

    private void btnProgListDobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgListDobActionPerformed
       VistaListaDoble ListaDoble = new VistaListaDoble();
        ListaDoble.setVisible(true);
    }//GEN-LAST:event_btnProgListDobActionPerformed

    private void btnProgListCircActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgListCircActionPerformed
        VistaListaCircular ListaCircular = new VistaListaCircular();
        ListaCircular.setVisible(true);
    }//GEN-LAST:event_btnProgListCircActionPerformed

    private void btnDescPilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescPilasActionPerformed
        JPanelPilas Pilas = new JPanelPilas();
        this.setVisible(true);
        Pilas.setSize(500,500); 
        Pilas.setLocation(0,0);
        content.removeAll();
        content.add( Pilas, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescPilasActionPerformed

    private void btnProgPilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgPilasActionPerformed
        progPila pila = new progPila();
        this.setVisible(true);
        pila.setSize(500,500); 
        pila.setLocation(0,0);
        content.removeAll();
        content.add( pila, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnProgPilasActionPerformed

    private void btnDescColasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescColasActionPerformed
        JPanelColas Colas = new JPanelColas();
        this.setVisible(true);
        Colas.setSize(500,500); 
        Colas.setLocation(0,0);
        content.removeAll();
        content.add( Colas, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescColasActionPerformed

    private void btnProgColasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgColasActionPerformed
        progCola cola = new progCola();
        this.setVisible(true);
        cola.setSize(500,500); 
        cola.setLocation(0,0);
        content.removeAll();
        content.add( cola, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnProgColasActionPerformed

    private void btnDescArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescArbolActionPerformed
        JPanelArboles Arbol = new JPanelArboles();
        this.setVisible(true);
        Arbol.setSize(500,500); 
        Arbol.setLocation(0,0);
        content.removeAll();
        content.add( Arbol, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescArbolActionPerformed

    private void btnProgArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgArbolActionPerformed
        viewTree Arbol = new viewTree();
        Arbol.setVisible(true);
    }//GEN-LAST:event_btnProgArbolActionPerformed

    private void btnPEPilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEPilasActionPerformed
        JPanelPEPilas pila = new JPanelPEPilas();
        this.setVisible(true);
        pila.setSize(500,500); 
        pila.setLocation(0,0);
        content.removeAll();
        content.add( pila, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEPilasActionPerformed

    private void btnAlgListSimpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgListSimpActionPerformed
        JPanelListasSimplesAlg AlgList = new JPanelListasSimplesAlg();
        this.setVisible(true);
        AlgList.setSize(500,500); 
       AlgList.setLocation(0,0);
        content.removeAll();
        content.add( AlgList, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgListSimpActionPerformed

    private void btnPEListSimpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEListSimpActionPerformed
            JPanelPEListasSimples PEList = new JPanelPEListasSimples();
        this.setVisible(true);
        PEList.setSize(500,500); 
      PEList.setLocation(0,0);
        content.removeAll();
        content.add( PEList, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEListSimpActionPerformed

    private void btnDescProgListSimpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgListSimpActionPerformed
            JPanelExpProgramaListasSimp ExpList = new JPanelExpProgramaListasSimp();
        this.setVisible(true);
       ExpList.setSize(500,500); 
      ExpList.setLocation(0,0);
        content.removeAll();
        content.add( ExpList, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgListSimpActionPerformed

    private void btnDescListDobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescListDobActionPerformed
            JPanelListasDobles ListDob = new JPanelListasDobles();
        this.setVisible(true);
       ListDob.setSize(500,500); 
      ListDob.setLocation(0,0);
        content.removeAll();
        content.add( ListDob, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescListDobActionPerformed

    private void btnAlgListDobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgListDobActionPerformed
             JPanelListasDoblesAlg ListDobAlg = new JPanelListasDoblesAlg();
        this.setVisible(true);
       ListDobAlg.setSize(500,500); 
     ListDobAlg.setLocation(0,0);
        content.removeAll();
        content.add( ListDobAlg, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgListDobActionPerformed

    private void btnPEListDobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEListDobActionPerformed
             JPanelPEListasDobles PEListDob = new JPanelPEListasDobles();
        this.setVisible(true);
       PEListDob.setSize(500,500); 
     PEListDob.setLocation(0,0);
        content.removeAll();
        content.add( PEListDob, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEListDobActionPerformed

    private void btnDescProgListDobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgListDobActionPerformed
             JPanelExpProgramaListDob ExpListDob = new JPanelExpProgramaListDob();
        this.setVisible(true);
       ExpListDob.setSize(500,500); 
     ExpListDob.setLocation(0,0);
        content.removeAll();
        content.add( ExpListDob, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgListDobActionPerformed

    private void btnDescListCircActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescListCircActionPerformed
        JPanelListasCirculares ListCirc = new JPanelListasCirculares();
        this.setVisible(true);
        ListCirc.setSize(500,500); 
        ListCirc.setLocation(0,0);
        content.removeAll();
        content.add( ListCirc, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescListCircActionPerformed

    private void btnAlgListCircActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgListCircActionPerformed
        JPanelListasCircularesAlg AlgListCirc = new JPanelListasCircularesAlg();
        this.setVisible(true);
        AlgListCirc.setSize(500,500); 
        AlgListCirc.setLocation(0,0);
        content.removeAll();
        content.add( AlgListCirc, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgListCircActionPerformed

    private void btnPEListCircActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEListCircActionPerformed
        JPanelPEListasCirculares PEListCirc = new JPanelPEListasCirculares();
        this.setVisible(true);
        PEListCirc.setSize(500,500); 
        PEListCirc.setLocation(0,0);
        content.removeAll();
        content.add( PEListCirc, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEListCircActionPerformed

    private void btnDescProgListCircActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgListCircActionPerformed
        JPanelExpProgramaListCirc ExpListCirc = new JPanelExpProgramaListCirc();
        this.setVisible(true);
        ExpListCirc.setSize(500,500); 
        ExpListCirc.setLocation(0,0);
        content.removeAll();
        content.add( ExpListCirc, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgListCircActionPerformed

    private void btnDescProgArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgArbolActionPerformed
        JPanelExpProgramaArboles Explicacion = new JPanelExpProgramaArboles();
        this.setVisible(true);
        Explicacion.setSize(500,500); 
        Explicacion.setLocation(0,0);
        content.removeAll();
        content.add( Explicacion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgArbolActionPerformed

    private void btnPEArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEArbolActionPerformed
        JPanelPEArboles Prueba = new JPanelPEArboles();
        this.setVisible(true);
        Prueba.setSize(500,500); 
        Prueba.setLocation(0,0);
        content.removeAll();
        content.add( Prueba, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEArbolActionPerformed

    private void btnAlgArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgArbolActionPerformed
        JPanelArbolesAlg Algoritmos = new JPanelArbolesAlg();
        this.setVisible(true);
        Algoritmos.setSize(500,500); 
        Algoritmos.setLocation(0,0);
        content.removeAll();
        content.add( Algoritmos, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgArbolActionPerformed

    private void btnDescProgPilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgPilasActionPerformed
        JPanelExpProgramaPilas Explicacion = new JPanelExpProgramaPilas();
        this.setVisible(true);
        Explicacion.setSize(500,500); 
        Explicacion.setLocation(0,0);
        content.removeAll();
        content.add( Explicacion, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgPilasActionPerformed

    private void btnAlgPilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgPilasActionPerformed
        JPanelPilasAlg Algoritmos = new JPanelPilasAlg();
        this.setVisible(true);
        Algoritmos.setSize(500,500); 
        Algoritmos.setLocation(0,0);
        content.removeAll();
        content.add( Algoritmos, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgPilasActionPerformed

    private void btnDescProgColasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescProgColasActionPerformed
        JPanelExpProgramaColas Colas = new JPanelExpProgramaColas();
        this.setVisible(true);
        Colas.setSize(500,500); 
        Colas.setLocation(0,0);
        content.removeAll();
        content.add( Colas, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnDescProgColasActionPerformed

    private void btnPEColasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPEColasActionPerformed
        JPanelPEColas Colas = new JPanelPEColas();
        this.setVisible(true);
        Colas.setSize(500,500); 
        Colas.setLocation(0,0);
        content.removeAll();
        content.add( Colas, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnPEColasActionPerformed

    private void btnAlgColasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlgColasActionPerformed
        JPanelColasAlg Colas = new JPanelColasAlg();
        this.setVisible(true);
        Colas.setSize(500,500); 
        Colas.setLocation(0,0);
        content.removeAll();
        content.add( Colas, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_btnAlgColasActionPerformed
    private int solicitarTamanoArreglo() {
        try {
            // Mostrar un JOptionPane para obtener el tamaño del arreglo
            String tamanoArregloStr = JOptionPane.showInputDialog("Ingrese el tamaño del arreglo:");
            return Integer.parseInt(tamanoArregloStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido como tamaño del arreglo.");
            return solicitarTamanoArreglo(); // Llamada recursiva en caso de entrada incorrecta
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem BtnAlgBusqueda;
    private javax.swing.JMenuItem BtnAlgOrdenamiento;
    private javax.swing.JMenuItem BtnAlgRecursividad;
    private javax.swing.JMenuItem BtnDescProgBusq;
    private javax.swing.JMenuItem BtnDescProgOrd;
    private javax.swing.JMenuItem BtnDescProgRecur;
    private javax.swing.JMenuItem BtnPEBusqueda;
    private javax.swing.JMenuItem BtnPEOrdenamiento;
    private javax.swing.JMenuItem BtnProgBusqueda;
    private javax.swing.JMenuItem BtnProgOrdenamiento;
    private javax.swing.JMenuItem BtnProgRecursividad;
    private javax.swing.JMenuItem BtnQueBusqueda;
    private javax.swing.JMenuItem BtnQueEsRecursividad;
    private javax.swing.JMenuItem BtnQueOrdenamiento;
    private javax.swing.JMenuBar MenuProyecto;
    private javax.swing.JMenu MnCerrar;
    private javax.swing.JMenu Mnu2doParcial;
    private javax.swing.JMenu MnuArbol;
    private javax.swing.JMenu MnuArreglo;
    private javax.swing.JMenu MnuBusqueda;
    private javax.swing.JMenu MnuColas;
    private javax.swing.JMenuItem MnuItemAlgArrg;
    private javax.swing.JMenuItem MnuItemArregloExp;
    private javax.swing.JMenuItem MnuItemDescArrg;
    private javax.swing.JMenuItem MnuItemExpIter;
    private javax.swing.JMenuItem MnuItemPEArrg;
    private javax.swing.JMenuItem MnuItemPEIterRecur;
    private javax.swing.JMenuItem MnuItemProgArrg;
    private javax.swing.JMenuItem MnuItemProgIter;
    private javax.swing.JMenuItem MnuItemQueIteracion;
    private javax.swing.JMenu MnuItems;
    private javax.swing.JMenu MnuListCirc;
    private javax.swing.JMenu MnuListDob;
    private javax.swing.JMenu MnuListSimp;
    private javax.swing.JMenu MnuListas;
    private javax.swing.JMenu MnuOrdenamiento;
    private javax.swing.JMenu MnuPilas;
    private javax.swing.JMenu MnuRecursividad;
    private javax.swing.JMenuItem btnAlgArbol;
    private javax.swing.JMenuItem btnAlgColas;
    private javax.swing.JMenuItem btnAlgListCirc;
    private javax.swing.JMenuItem btnAlgListDob;
    private javax.swing.JMenuItem btnAlgListSimp;
    private javax.swing.JMenuItem btnAlgPilas;
    private javax.swing.JMenuItem btnDescArbol;
    private javax.swing.JMenuItem btnDescColas;
    private javax.swing.JMenuItem btnDescListCirc;
    private javax.swing.JMenuItem btnDescListDob;
    private javax.swing.JMenuItem btnDescListSimp;
    private javax.swing.JMenuItem btnDescPilas;
    private javax.swing.JMenuItem btnDescProgArbol;
    private javax.swing.JMenuItem btnDescProgColas;
    private javax.swing.JMenuItem btnDescProgListCirc;
    private javax.swing.JMenuItem btnDescProgListDob;
    private javax.swing.JMenuItem btnDescProgListSimp;
    private javax.swing.JMenuItem btnDescProgPilas;
    private javax.swing.JMenuItem btnPEArbol;
    private javax.swing.JMenuItem btnPEColas;
    private javax.swing.JMenuItem btnPEListCirc;
    private javax.swing.JMenuItem btnPEListDob;
    private javax.swing.JMenuItem btnPEListSimp;
    private javax.swing.JMenuItem btnPEPilas;
    private javax.swing.JMenuItem btnProgArbol;
    private javax.swing.JMenuItem btnProgColas;
    private javax.swing.JMenuItem btnProgListCirc;
    private javax.swing.JMenuItem btnProgListDob;
    private javax.swing.JMenuItem btnProgListSimp;
    private javax.swing.JMenuItem btnProgPilas;
    private javax.swing.JPanel content;
    private javax.swing.JLabel iconBckground;
    private javax.swing.JMenuItem mnitCerrar;
    // End of variables declaration//GEN-END:variables
}
