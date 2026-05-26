package Recursividad;
import javax.swing.JOptionPane;
public class JFrameProgRecursividad extends javax.swing.JFrame {
    public JFrameProgRecursividad(String nombre) {
        initComponents();
        this.nombre = nombre;
        this.setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lNum = new javax.swing.JLabel();
        textNum = new javax.swing.JTextField();
        BtCalcular = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtResult = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lNum.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        lNum.setText("Número a ingresar:");
        getContentPane().add(lNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));
        getContentPane().add(textNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, 190, 30));

        BtCalcular.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        BtCalcular.setText("Calcular a  binario");
        BtCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtCalcularActionPerformed(evt);
            }
        });
        getContentPane().add(BtCalcular, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 280, 260, 50));

        jLabel1.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        jLabel1.setText("Resultado:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, -1, -1));

        txtResult.setEditable(false);
        getContentPane().add(txtResult, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 200, 30));

        jLabel2.setFont(new java.awt.Font("Montserrat SemiBold", 0, 24)); // NOI18N
        jLabel2.setText("Convertidor de entero a binario ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/wallpaper500x500.jpg"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtCalcularActionPerformed
        try {
        int numero = Integer.parseInt(textNum.getText());

        // Validar que el número sea mayor o igual a cero
        if (numero < 0) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número mayor o igual a cero.");
            return;
        }

        String binario = binario(numero);
        txtResult.setText(binario);
        if (numero == 0) {
            JOptionPane.showMessageDialog(null, "Este es el caso base sacar binario de 0");
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
    }
    }//GEN-LAST:event_BtCalcularActionPerformed
  
    private String binario (int numero){
        if (numero==0){
            return "0";
            
        }else{
            int resto = numero%2;
            int cociente = numero/2;
            return binario(cociente )+ resto;
        }
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtCalcular;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lNum;
    private javax.swing.JTextField textNum;
    private javax.swing.JTextField txtResult;
    // End of variables declaration//GEN-END:variables
    private String nombre;
}

