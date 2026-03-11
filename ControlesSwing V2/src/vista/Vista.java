
package vista;

import javax.swing.table.DefaultTableModel;

public class Vista extends javax.swing.JFrame {

   public DefaultTableModel modelo;
   
    public Vista() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btgOperaciones = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtVal1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtVal2 = new javax.swing.JTextField();
        txtRes = new javax.swing.JTextField();
        btnSumar = new javax.swing.JButton();
        btnRestar = new javax.swing.JButton();
        btnMultiplicar = new javax.swing.JButton();
        btnDividir = new javax.swing.JButton();
        chbSumar = new javax.swing.JCheckBox();
        chbRestar = new javax.swing.JCheckBox();
        chbMultiplicar = new javax.swing.JCheckBox();
        chbDividir = new javax.swing.JCheckBox();
        rdbSumar = new javax.swing.JRadioButton();
        rdbRestar = new javax.swing.JRadioButton();
        rdbMultiplicar = new javax.swing.JRadioButton();
        cmbOperaciones = new javax.swing.JComboBox<>();
        rdbDividir = new javax.swing.JRadioButton();
        btnSalir = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnValidar1 = new javax.swing.JButton();
        btnValidar2 = new javax.swing.JButton();
        btnValidar3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOperaciones = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnAgregar = new javax.swing.JButton();
        btnLimpiarTabla = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Operaciones básicas");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 250, -1));

        jLabel2.setText("Valor 1");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 59, 46, -1));
        getContentPane().add(txtVal1, new org.netbeans.lib.awtextra.AbsoluteConstraints(85, 56, 71, -1));

        jLabel3.setText("Valor 2");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 90, 48, -1));
        getContentPane().add(txtVal2, new org.netbeans.lib.awtextra.AbsoluteConstraints(85, 90, 71, -1));

        txtRes.setEditable(false);
        getContentPane().add(txtRes, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 138, 380, -1));

        btnSumar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSumar.setText("+");
        getContentPane().add(btnSumar, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 178, -1, -1));

        btnRestar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRestar.setText("-");
        getContentPane().add(btnRestar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, -1, -1));

        btnMultiplicar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMultiplicar.setText("*");
        getContentPane().add(btnMultiplicar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, -1, -1));

        btnDividir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDividir.setText("/");
        getContentPane().add(btnDividir, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 180, -1, -1));

        chbSumar.setText("Sumar");
        getContentPane().add(chbSumar, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 224, -1, -1));

        chbRestar.setText("Restar");
        getContentPane().add(chbRestar, new org.netbeans.lib.awtextra.AbsoluteConstraints(99, 224, -1, -1));

        chbMultiplicar.setText("Multiplicar");
        getContentPane().add(chbMultiplicar, new org.netbeans.lib.awtextra.AbsoluteConstraints(161, 224, -1, -1));

        chbDividir.setText("Dividir");
        getContentPane().add(chbDividir, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 226, 70, -1));

        btgOperaciones.add(rdbSumar);
        rdbSumar.setText("Sumar");
        getContentPane().add(rdbSumar, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 262, -1, -1));

        btgOperaciones.add(rdbRestar);
        rdbRestar.setText("Restar");
        getContentPane().add(rdbRestar, new org.netbeans.lib.awtextra.AbsoluteConstraints(99, 262, -1, -1));

        btgOperaciones.add(rdbMultiplicar);
        rdbMultiplicar.setText("Multiplicar");
        getContentPane().add(rdbMultiplicar, new org.netbeans.lib.awtextra.AbsoluteConstraints(161, 262, 90, -1));

        cmbOperaciones.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sumar", "Restar", "Multiplicar", "Dividir" }));
        getContentPane().add(cmbOperaciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, -1, -1));

        btgOperaciones.add(rdbDividir);
        rdbDividir.setText("Dividir");
        getContentPane().add(rdbDividir, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 260, 70, 20));

        btnSalir.setText("Salir");
        getContentPane().add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 180, 63, -1));

        btnLimpiar.setText("Limpiar");
        getContentPane().add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, -1, -1));
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 37, 10));
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 180, 40, 20));

        btnValidar1.setText("Validar");
        getContentPane().add(btnValidar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 230, 80, -1));

        btnValidar2.setText("Validar");
        getContentPane().add(btnValidar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 260, 80, -1));

        btnValidar3.setText("Validar");
        getContentPane().add(btnValidar3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 300, -1, -1));

        tblOperaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        jScrollPane1.setViewportView(tblOperaciones);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, -1, 80));
        getContentPane().add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 494, 10));

        btnAgregar.setText("Agregar");
        getContentPane().add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, -1, -1));

        btnLimpiarTabla.setText("Limpiar Tabla");
        getContentPane().add(btnLimpiarTabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.ButtonGroup btgOperaciones;
    public javax.swing.JButton btnAgregar;
    public javax.swing.JButton btnDividir;
    public javax.swing.JButton btnLimpiar;
    public javax.swing.JButton btnLimpiarTabla;
    public javax.swing.JButton btnMultiplicar;
    public javax.swing.JButton btnRestar;
    public javax.swing.JButton btnSalir;
    public javax.swing.JButton btnSumar;
    public javax.swing.JButton btnValidar1;
    public javax.swing.JButton btnValidar2;
    public javax.swing.JButton btnValidar3;
    public javax.swing.JCheckBox chbDividir;
    public javax.swing.JCheckBox chbMultiplicar;
    public javax.swing.JCheckBox chbRestar;
    public javax.swing.JCheckBox chbSumar;
    public javax.swing.JComboBox<String> cmbOperaciones;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    public javax.swing.JRadioButton rdbDividir;
    public javax.swing.JRadioButton rdbMultiplicar;
    public javax.swing.JRadioButton rdbRestar;
    public javax.swing.JRadioButton rdbSumar;
    public javax.swing.JTable tblOperaciones;
    public javax.swing.JTextField txtRes;
    public javax.swing.JTextField txtVal1;
    public javax.swing.JTextField txtVal2;
    // End of variables declaration//GEN-END:variables
}
