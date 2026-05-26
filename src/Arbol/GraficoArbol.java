package Arbol;
import java.awt.*;
import java.util.HashMap;
import javax.swing.*;
public class GraficoArbol extends JPanel {
    private BaseArbol arbolito;
    private HashMap Sub = null;
    private HashMap posNdos = null;
    private FontMetrics fmt = null;
    private Dimension vacio = new Dimension(0, 0);
    private int family = 20, hijo = 30;
    private boolean base = true;
    public GraficoArbol(BaseArbol arbolito) {
        this.arbolito = arbolito;
        this.setBackground(Color.white);
        posNdos = new HashMap();
        Sub = new HashMap();
        base = true;
        repaint();
    }
    private void calcularPoss() {
        posNdos.clear();
        Sub.clear();
        Nodo inicio = this.arbolito.getRaiz();
        if (inicio != null) {
            cTamanioSub(inicio);
            calcularP(inicio, Integer.MAX_VALUE, Integer.MAX_VALUE, 0);
        }
    }
    private Dimension cTamanioSub(Nodo nv) {
        if (nv == null) {
            return new Dimension(0, 0);
        }
        Dimension ld = cTamanioSub(nv.getIz());
        Dimension rd = cTamanioSub(nv.getDr());
        int h = fmt.getHeight() + family + Math.max(ld.height, rd.height);
        int w = ld.width + hijo + rd.width;
        Dimension d = new Dimension(w, h);
        Sub.put(nv, d);
        return d;
    }
    private void calcularP(Nodo n, int left, int right, int top) {
        if (n == null) {
            return;
        }
        Dimension ld = (Dimension) Sub.get(n.getIz());
        if (ld == null) {
            ld = vacio;
        }
        Dimension rd = (Dimension) Sub.get(n.getDr());
        if (rd == null) {
            rd = vacio;
        }
        int center = 0;
        if (right != Integer.MAX_VALUE) {
            center = right - rd.width - hijo / 2;
        } else if (left != Integer.MAX_VALUE) {
            center = left + ld.width + hijo / 2;
        }
        int width = fmt.stringWidth(n.getDato() + "");
        posNdos.put(n, new Rectangle(center - width / 2 - 3, top, width + 6, fmt.getHeight()));
        calcularP(n.getIz(), Integer.MAX_VALUE, center - hijo / 2, top + fmt.getHeight() + family);
        calcularP(n.getDr(), center + hijo / 2, Integer.MAX_VALUE, top + fmt.getHeight() + family);
    }
    private void disenArbol(Graphics2D g, Nodo nd, int pntX, int pntY, int ax) {
        if (nd == null) 
            return;        
        Rectangle r = (Rectangle) posNdos.get(nd);
        g.draw(r);
        g.drawString(nd.getDato() + "", r.x + 3, r.y + ax);
        if (pntX != Integer.MAX_VALUE) {
            g.drawLine(pntX, pntY, (int) (r.x + r.width / 2), r.y);
        }
        disenArbol(g, nd.getIz(), (int) (r.x + r.width / 2), r.y + r.height, ax);
        disenArbol(g, nd.getDr(), (int) (r.x + r.width / 2), r.y + r.height, ax);
    }    
    @Override
    public void paint(Graphics g){
        super.paint(g);
        fmt = g.getFontMetrics();       
        if(base){
            calcularPoss();
            base = false;
        }
        Graphics2D g2d = (Graphics2D) g;
         g2d.translate(getWidth() / 2, family);
         disenArbol(g2d, this.arbolito.getRaiz(), Integer.MAX_VALUE, Integer.MAX_VALUE, 
                  fmt.getLeading() + fmt.getAscent());
         fmt = null;
    }
    }


