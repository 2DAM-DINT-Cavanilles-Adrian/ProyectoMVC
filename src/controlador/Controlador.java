package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import Modelo.modelo;
import vista.Vista;

public class Controlador implements ActionListener {
    private final Vista view;
    private final modelo model;

    public Controlador(Vista view, modelo model) {
        this.view = view;
        this.model = model;

        // Registrar todos los botones
        this.view.btnMultiplicar.addActionListener(this);
        this.view.btnSumar.addActionListener(this);
        this.view.btnRestar.addActionListener(this);
        this.view.btnDividir.addActionListener(this);
    }

    public void iniciar() {
        view.setTitle("Calculadora MVC");
        view.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            model.setNumeroUno(Integer.parseInt(view.txtNumeroUno.getText()));
            model.setNumeroDos(Integer.parseInt(view.txtNumeroDos.getText()));

            if (e.getSource() == view.btnSumar) {
                model.sumar();
            } else if (e.getSource() == view.btnRestar) {
                model.restar();
            } else if (e.getSource() == view.btnMultiplicar) {
                model.multiplicar();
            } else if (e.getSource() == view.btnDividir) {
                // VALIDACIÓN: División entre cero
                if (model.getNumeroDos() == 0) {
                    JOptionPane.showMessageDialog(view, "No se puede dividir entre cero", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                model.dividir();
            }

            view.txtResultado.setText(String.valueOf(model.getResultado()));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Ingresa solo números válidos", "Error de datos", JOptionPane.ERROR_MESSAGE);
        }
    }
}