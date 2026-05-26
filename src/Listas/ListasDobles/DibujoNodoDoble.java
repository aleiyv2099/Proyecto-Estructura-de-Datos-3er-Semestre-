package Listas.ListasDobles;
import Controlador.Dibujo;
import Modelo.ListaDoble;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
public class DibujoNodoDoble extends javax.swing.JPanel {
    Dibujo db=new Dibujo();
    String nombre;
    int cont=0;
    ListaDoble ls=new ListaDoble();    
    public DibujoNodoDoble(int cont,String nombre,ListaDoble ls) {
        initComponents();
        this.setOpaque(true);
        this.setSize(new Dimension(3000,20));
        this.setBackground(Color.black);
        this.cont=cont;
        this.nombre=nombre;
        this.ls=ls;}
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
        String currentDirectory = System.getProperty("user.dir");
        String imagesPath = currentDirectory + File.separator + "src" + File.separator + "imagenes";
        String nod3ImagePath = imagesPath + File.separator + "nodod2.png"; 
        Image imagen = new ImageIcon(nod3ImagePath).getImage();            
            g.setColor(Color.white);
            g.fillRect(0, 0, getSize().width, getSize().height);             
            int disNodo = 50, aumentoNodo = 135;
            int disNombre = 80, aumentoNombre = 130;            
            for (int i = 0; i < cont; i++) {
                g.drawImage(imagen, disNodo, 25, 140, 50, this);
                disNodo += aumentoNodo;
                this.setSize(disNodo + 200, 21);
                g.setColor(Color.blue);
                g.drawString(ls.get(i).getDato().getNombres(), disNombre, 55);
                this.repaint();
                disNombre += aumentoNombre;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar la imagen: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }}   
    @SuppressWarnings("unchecked")    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
    }



