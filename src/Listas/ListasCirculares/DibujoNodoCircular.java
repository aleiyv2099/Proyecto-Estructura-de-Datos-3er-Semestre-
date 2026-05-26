package Listas.ListasCirculares;
import Controlador.Dibujo;
import Modelo.ListaCircular;
import Modelo.ListaSimple;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.swing.JPanel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
public class DibujoNodoCircular extends JPanel {
    private Dibujo db = new Dibujo();
    private String nombre;
    private int cont = 0;
    private ListaCircular lc = new ListaCircular();
    public DibujoNodoCircular(int cont, String nombre, ListaCircular lc) {
        initComponents(); // Asegúrate de que initComponents() esté presente en tu clase
        this.setOpaque(true);
        this.setSize(new Dimension(3000, 20));
        this.setBackground(Color.black);
        this.cont = cont;
        this.nombre = nombre;
        this.lc = lc;}
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        String currentDirectory = System.getProperty("user.dir");
        String imagesPath = currentDirectory + File.separator + "src" + File.separator + "imagenes";
        String nod3ImagePath = imagesPath + File.separator + "nododob.png"; 
        String nod4ImagePath = imagesPath + File.separator + "nododob3.png";
        Image imagen = new ImageIcon(nod3ImagePath).getImage();
        Image imagen2 = new ImageIcon(nod4ImagePath).getImage();
        g.setColor(Color.white);
        g.fillRect(0, 0, getSize().width, getSize().height);
        int disNodo = 50, aumentoNodo = 115;
        int disNombre = 77, aumentoNombre = 115;
        for (int i = 0; i < cont; i++) {
            if (i == 0) {
                g.drawImage(imagen, 10, 35, 167, 50, this);
            } else {
                g.drawImage(imagen2, disNodo, 35, 167, 50,  this);
            }
            disNodo += aumentoNodo;
            this.setSize(disNodo + 200, 21);
            g.setColor(Color.blue);
            if (lc.get(i) != null && lc.get(i).getDato() != null) {
                g.drawString(lc.get(i).getDato().getNombres(), disNombre, 55);
            }
            disNombre += aumentoNombre;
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




