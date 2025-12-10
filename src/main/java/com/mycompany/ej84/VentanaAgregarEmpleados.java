/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.ej84;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Migue
 */
public class VentanaAgregarEmpleados extends javax.swing.JFrame {
private ListaEmpleados lista;
    
    
        public VentanaAgregarEmpleados(ListaEmpleados lista) {
        initComponents();
        this.lista = lista;
        setTitle("Agregar Empleado");  
        setSize(300,400); 
        setLocationRelativeTo(null); 
        setResizable(false);
        grupoGenero.add(masculino);
        grupoGenero.add(femenino);
        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel();
        modeloSpinner.setMinimum(1);
        modeloSpinner.setMaximum(31);
        modeloSpinner.setValue(30);
        campoNumeroDias.setModel(modeloSpinner) ;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoGenero = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        campoSalarioDia = new javax.swing.JTextField();
        campoPensiones = new javax.swing.JTextField();
        campoAportesSalud = new javax.swing.JTextField();
        campoOtrosIngresos = new javax.swing.JTextField();
        campoNombre = new javax.swing.JTextField();
        campoApellidos = new javax.swing.JTextField();
        masculino = new javax.swing.JRadioButton();
        femenino = new javax.swing.JRadioButton();
        campoCargo = new javax.swing.JComboBox<>();
        campoNumeroDias = new javax.swing.JSpinner();
        agregar = new javax.swing.JButton();
        limpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Agregar Empleado");
        setPreferredSize(new java.awt.Dimension(313, 420));
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel1.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("Apellidos:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Salario por día:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Cargo:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Días trabajados al mes:");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Género:");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Otros ingresos:");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel8.setText("Aportes pensiones:");

        jLabel9.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel9.setText("Pagos por salud:");

        campoSalarioDia.addActionListener(this::campoSalarioDiaActionPerformed);

        campoPensiones.addActionListener(this::campoPensionesActionPerformed);

        campoAportesSalud.addActionListener(this::campoAportesSaludActionPerformed);

        campoOtrosIngresos.addActionListener(this::campoOtrosIngresosActionPerformed);

        campoNombre.addActionListener(this::campoNombreActionPerformed);

        campoApellidos.addActionListener(this::campoApellidosActionPerformed);

        grupoGenero.add(masculino);
        masculino.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        masculino.setText("Masculino");
        masculino.addActionListener(this::masculinoActionPerformed);

        grupoGenero.add(femenino);
        femenino.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        femenino.setText("Femenino");

        campoCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Directivo", "Estratégico", "Operativo", " " }));

        agregar.setText("Agregar");
        agregar.addActionListener(this::agregarActionPerformed);

        limpiar.setText("Borrar");
        limpiar.addActionListener(this::limpiarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(campoNumeroDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(limpiar)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(campoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(campoOtrosIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(campoAportesSalud, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(campoPensiones, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(campoApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(masculino, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(femenino, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(campoSalarioDia, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(campoCargo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(campoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(campoApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(campoCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(masculino))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(femenino)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(campoSalarioDia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(campoNumeroDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(campoOtrosIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(campoAportesSalud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(campoPensiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregar)
                    .addComponent(limpiar))
                .addGap(36, 36, 36))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
        public void limpiarCampos() {
            campoNombre.setText("");
            campoApellidos.setText("");
            campoSalarioDia.setText("");
            campoNumeroDias.setValue(0);
            campoOtrosIngresos.setText("");
            campoAportesSalud.setText("");
            campoPensiones.setText("");
}
    private void campoSalarioDiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoSalarioDiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoSalarioDiaActionPerformed

    private void campoPensionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoPensionesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoPensionesActionPerformed

    private void campoAportesSaludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoAportesSaludActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoAportesSaludActionPerformed

    private void campoOtrosIngresosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoOtrosIngresosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoOtrosIngresosActionPerformed

    private void campoNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoNombreActionPerformed

    private void campoApellidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoApellidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoApellidosActionPerformed

    private void masculinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_masculinoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_masculinoActionPerformed

    private void limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_limpiarActionPerformed
private void añadirEmpleado() {
    TipoCargo tipoC;
    String itemSeleccionado = (String) campoCargo.getSelectedItem();
    
    if (itemSeleccionado.equals("Directivo")) {
        tipoC = TipoCargo.DIRECTIVO;
    } else if (itemSeleccionado.equals("Estratégico")) {
        tipoC = TipoCargo.ESTRÁTEGICO;
    } else {
        tipoC = TipoCargo.OPERATIVO;
    }
    
    TipoGénero tipoG;
    if (masculino.isSelected()) {
        tipoG = TipoGénero.MASCULINO;
    } else {
        tipoG = TipoGénero.FEMENINO;
    }
    
    try {
        String valor1 = campoNombre.getText();
        String valor2 = campoApellidos.getText();
        double valor3 = Double.parseDouble(campoSalarioDia.getText());
        int valor4 = (int) campoNumeroDias.getValue();
        double valor5 = Double.parseDouble(campoOtrosIngresos.getText());
        double valor6 = Double.parseDouble(campoAportesSalud.getText());
        double valor7 = Double.parseDouble(campoPensiones.getText());
        
        Empleado e = new Empleado(valor1, valor2, tipoC, tipoG,
                valor3, valor4, valor5, valor6, valor7);
        lista.agregarEmpleado(e);
        
        JOptionPane.showMessageDialog(this, "El empleado ha sido agregado",
                "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Campo nulo o error en formato de número",
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        añadirEmpleado();
    }//GEN-LAST:event_agregarActionPerformed

public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new VentanaAgregarEmpleados(new ListaEmpleados()).setVisible(true);
        }
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregar;
    private javax.swing.JTextField campoApellidos;
    private javax.swing.JTextField campoAportesSalud;
    private javax.swing.JComboBox<String> campoCargo;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JSpinner campoNumeroDias;
    private javax.swing.JTextField campoOtrosIngresos;
    private javax.swing.JTextField campoPensiones;
    private javax.swing.JTextField campoSalarioDia;
    private javax.swing.JRadioButton femenino;
    private javax.swing.ButtonGroup grupoGenero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JButton limpiar;
    private javax.swing.JRadioButton masculino;
    // End of variables declaration//GEN-END:variables
}
