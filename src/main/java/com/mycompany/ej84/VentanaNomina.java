package com.mycompany.ej84;
import java.awt.Container;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Migue
 */
public class VentanaNomina extends javax.swing.JFrame {
    private ListaEmpleados lista;
    private Container contenedor;
    private static final java.util.logging.Logger logger = 
    java.util.logging.Logger.getLogger(VentanaNomina.class.getName());
    
   public VentanaNomina(ListaEmpleados lista) {
    contenedor = getContentPane(); 
    contenedor.setLayout(null);
    initComponents();
    this.lista = lista;
    setTitle("Nómina de Empleados");
    setSize(500, 500);
    setLocationRelativeTo(null);
    setResizable(false);  
    String[][] datos = lista.obtenerMatriz();
    String[] titulos = { "NOMBRE", "APELLIDOS", "SUELDO" };
    DefaultTableModel model = new DefaultTableModel(datos, titulos);
    JTable tabla = new JTable(model);
    tabla.setModel(model);     
    nómina.setText("Total nómina mensual = $ " + String.format("%.2f", lista.calcularTotalNómina()));
    contenedor.add(tabla);
}
private VentanaNomina() {
    this(new ListaEmpleados());  
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        empleados = new javax.swing.JLabel();
        nómina = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBounds(new java.awt.Rectangle(0, 0, 500, 400));
        setPreferredSize(new java.awt.Dimension(700, 700));

        empleados.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        empleados.setText("Lista de empleados");

        nómina.setText("jLabel2");

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabla);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(91, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(empleados, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(nómina, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(empleados)
                .addGap(18, 18, 18)
                .addComponent(nómina)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
java.awt.EventQueue.invokeLater(new Runnable() {
    public void run() {
        new VentanaNomina(new ListaEmpleados()).setVisible(true);
    }
});
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel empleados;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel nómina;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
