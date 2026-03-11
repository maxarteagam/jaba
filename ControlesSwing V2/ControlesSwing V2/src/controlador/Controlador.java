package controlador;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Modelo;
import vista.Vista;

public class Controlador implements ActionListener {

    //Atributs de la clase
    private final Modelo mo;
    private final Vista vi;

    //Definición o declaración de variables
    float res;

    //Format de salida
    DecimalFormat f = new DecimalFormat("###,###,###,###.##");

    //Asignar cabecera y valores a la tabla
    String cabecera[] = {"Valor 1", "Valor 2", "Operación"};
    String datos[][] = {};
    DefaultTableModel modelo = new DefaultTableModel(datos, cabecera);

    //Constructor
    public Controlador(Modelo mo, Vista vi) {
        this.mo = mo;
        this.vi = vi;

        //Adicionar los botones
        this.vi.btnSumar.addActionListener(e -> {
            Sumar(); 
        });
        this.vi.btnRestar.addActionListener(e -> {
            Restar();
        });
        this.vi.btnMultiplicar.addActionListener(e -> {
            Multiplicar();
        });
        this.vi.btnDividir.addActionListener(e -> {
            Dividir();
        });
        this.vi.btnLimpiar.addActionListener(e -> {
            btnLimpiar();
        });
        this.vi.btnSalir.addActionListener(e -> {
            System.exit(0);
        });

        this.vi.btnValidar1.addActionListener(e -> {
            btnValidar1();
        });
        this.vi.btnValidar2.addActionListener(e -> {
            btnValidar2();
        });
        this.vi.btnValidar3.addActionListener(e -> {
            btnValidar3();
        });
        this.vi.btnAgregar.addActionListener(e -> {
            btnAgregar();
        });
        this.vi.btnLimpiarTabla.addActionListener(e->{
            modelo.setRowCount(0);
        });
        this.vi.btnLimpiarTabla.addActionListener(e->{
            modelo.setRowCount(0);
        });

        //Adicionar los check box
        this.vi.chbSumar.addActionListener(this);
        this.vi.chbRestar.addActionListener(this);
        this.vi.chbMultiplicar.addActionListener(this);
        this.vi.chbDividir.addActionListener(this);

        //Adicionar los radio button
        this.vi.rdbSumar.addActionListener(this);
        this.vi.rdbRestar.addActionListener(this);
        this.vi.rdbMultiplicar.addActionListener(this);
        this.vi.rdbDividir.addActionListener(this);

        //Adicionar el combo box
        this.vi.cmbOperaciones.addActionListener(this);

        //Asignar el modelo a la tabla
        vi.tblOperaciones.setModel(modelo);
    }

    //Validar los check box
    public void btnValidar1() {

        if (vi.chbSumar.isSelected()) {
            Sumar();
        } else if (vi.chbRestar.isSelected()) {
            Restar();
        } else if (vi.chbMultiplicar.isSelected()) {
            Multiplicar();
        } else if (vi.chbDividir.isSelected()) {
            Dividir();
        }
    }

    //Validar los radio button
    public void btnValidar2() {

        if (vi.rdbSumar.isSelected()) {
            Sumar();
        } else if (vi.rdbRestar.isSelected()) {
            Restar();
        } else if (vi.rdbMultiplicar.isSelected()) {
            Multiplicar();
        } else if (vi.rdbDividir.isSelected()) {
            Dividir();
        }
    }

     //Validar el combo box
    public void btnValidar3() {
        switch (vi.cmbOperaciones.getSelectedIndex()) {
            case 0 -> Sumar();
            case 1 -> Restar();
            case 2 -> Multiplicar();
            case 3 -> Dividir();
        }
    }

    //Método para clocar un titulo a la vista y centrarla en la pantalla del PC
    public void Iniciar() {
        vi.setTitle("Operaciones básicas...");
        vi.setLocationRelativeTo(null);
    }

    //Método para limpiar el contenido de los atributos de la clase
    public void btnLimpiar() {
        vi.txtVal1.setText("");
        vi.txtVal2.setText("");
        vi.txtRes.setText("");
        vi.txtVal1.requestFocus();
    }

    public void obtenerDatos() {
        try {
            if (Datos()) {
                //Asignarle valores a los atributos de la clase
                mo.setVal1(Float.parseFloat(vi.txtVal1.getText()));
                mo.setVal2(Float.parseFloat(vi.txtVal2.getText()));
            } else {
                JOptionPane.showMessageDialog(null,
                        "<html><p style =\"color: red\">Error, los valores 1 y 2 no pueden estar en blanco o no numerico...</p></html>",
                        "Error", JOptionPane.ERROR_MESSAGE);
                btnLimpiar();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "<html><p style =\"color: red\">" + "Error </p></html>" + ex,
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Método para validar que los datos de entrada no estén en blanco
    public boolean Datos() {
        return !vi.txtVal1.getText().isEmpty() && !vi.txtVal2.getText().isEmpty();
    }

    public void Sumar() {
        obtenerDatos();
        res = mo.Sumar(mo.getVal1(), mo.getVal2());
        vi.txtRes.setText(vi.txtVal1.getText() + " + " + vi.txtVal2.getText() + " = " + f.format(res));
        colorBlue();
    }

    public void Restar() {
        obtenerDatos();
        res = mo.Restar(mo.getVal1(), mo.getVal2());
        vi.txtRes.setText(vi.txtVal1.getText() + " - " + vi.txtVal2.getText() + " = " + f.format(res));
        colorBlue();
    }

    public void Multiplicar() {
        obtenerDatos();
        res = mo.Multiplicar(mo.getVal1(), mo.getVal2());
        vi.txtRes.setText(vi.txtVal1.getText() + " * " + vi.txtVal2.getText() + " = " + f.format(res));
        colorBlue();
    }

    public void Dividir() {
        obtenerDatos();
        res = mo.Dividir(mo.getVal1(), mo.getVal2());
        if (res == -99) {
            vi.txtRes.setText("ERROR no se puede dividir entre 0...");
            colorRed();
        } else {
            vi.txtRes.setText(vi.txtVal1.getText() + " / " + vi.txtVal2.getText() + " = " + f.format(res));
            vi.txtRes.setForeground(Color.blue);
            colorBlue();
        }
    }

    public void colorBlue() {
        vi.txtRes.setForeground(Color.blue);
    }

    public void colorRed() {
        vi.txtRes.setForeground(Color.red);
    }

    //Agregar información a la tabla
    public void btnAgregar() {
        Object contenido[] = {vi.txtVal1.getText(), vi.txtVal2.getText(), vi.txtRes.getText()};
        modelo.addRow(contenido);
    }

    //Se valida la acción de cada botón definido en la vista
    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
