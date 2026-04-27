package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormularioContacto extends JFrame implements ActionListener {

    private JTextField txtNombre, txtApellido, txtDni, txtPasaporte, txtTelefono, txtCp, txtDomicilio;
    private JButton btnValidar, btnLimpiar, btnCerrar;

    public FormularioContacto() {
        // Creación y configuración de la ventana
        super("Carga de contacto");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel de datos
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new GridLayout(7, 2, 5, 5));

        panelDatos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        panelDatos.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelDatos.add(txtApellido);

        panelDatos.add(new JLabel("Dni:"));
        txtDni = new JTextField();
        panelDatos.add(txtDni);

        panelDatos.add(new JLabel("Pasaporte:"));
        txtPasaporte = new JTextField();
        panelDatos.add(txtPasaporte);

        panelDatos.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        panelDatos.add(txtTelefono);

        panelDatos.add(new JLabel("Código Postal:"));
        txtCp = new JTextField();
        panelDatos.add(txtCp);

        panelDatos.add(new JLabel("Domicilio:"));
        txtDomicilio = new JTextField();
        panelDatos.add(txtDomicilio);

        //VALIDACIONES

        // Nombre y apellido: Letras y espacios y máximo 20 caracteres
        KeyAdapter soloLetrasAdapter = new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                JTextField field = (JTextField) e.getSource();
                if (!Character.isLetter(c) && c != ' ') {
                    e.consume(); // Ignora el carácter si no es letra
                }
                if (field.getText().length() >= 20) {
                    e.consume(); // Bloquea si llega al límite de 20
                }
            }
        };
        txtNombre.addKeyListener(soloLetrasAdapter);
        txtApellido.addKeyListener(soloLetrasAdapter);

        // Dni: Máximo 8 dígitos, solo números
        txtDni.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) || txtDni.getText().length() >= 8) {
                    e.consume();
                }
            }
        });

        // Pasaporte: 1 letra seguida de 8 dígitos (máximo 9)
        txtPasaporte.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                int length = txtPasaporte.getText().length();
                char c = e.getKeyChar();
                if (length == 0 && !Character.isLetter(c)) e.consume(); // Primer char debe ser letra
                if (length > 0 && !Character.isDigit(c)) e.consume(); // El resto deben ser números
                if (length >= 9) e.consume(); // Máximo 9 caracteres
            }
        });

        // Teléfono: Caracteres especiales y números
        txtTelefono.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '+' && c != '(' && c != ')' && c != '-' && c != ' ') {
                    e.consume();
                }
            }
        });

        // Código Postal: Solo 4 dígitos numéricos
        txtCp.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) || txtCp.getText().length() >= 4) {
                    e.consume();
                }
            }
        });

        // Domicilio: Máximo 50 caracteres
        txtDomicilio.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (txtDomicilio.getText().length() >= 50) e.consume();
            }
        });

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout());

        btnValidar = new JButton("Validar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        // Suscribir los botones al ActionListener actual
        btnValidar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnCerrar.addActionListener(this);

        panelBotones.add(btnValidar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // Agregar los paneles al contenedor principal usando BorderLayout
        Container cp = getContentPane();
        cp.add(panelDatos, BorderLayout.CENTER);
        cp.add(panelBotones, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == btnCerrar) {
            System.exit(0);
        }
        else if (origen == btnLimpiar) {
            txtNombre.setText("");
            txtApellido.setText("");
            txtDni.setText("");
            txtPasaporte.setText("");
            txtTelefono.setText("");
            txtCp.setText("");
            txtDomicilio.setText("");
        }
        else if (origen == btnValidar) {
            // VALIDACIONES
            String dniStr = txtDni.getText();
            String pasaporteStr = txtPasaporte.getText();

            if (!dniStr.isEmpty() && !pasaporteStr.isEmpty()) {
                mostrarError("No puede completar Dni y Pasaporte simultáneamente. Solo uno de ellos debe llevar un valor.");
                return;
            }
            if (dniStr.isEmpty() && pasaporteStr.isEmpty()) {
                mostrarError("Debe ingresar un DNI o un Pasaporte.");
                return;
            }

            if (!dniStr.isEmpty()) {
                if (dniStr.length() != 8) {
                    mostrarError("El DNI debe tener 8 dígitos.");
                    return;
                }
                long dniVal = Long.parseLong(dniStr);
                if (dniVal < 10000000 || dniVal > 60000000) {
                    mostrarError("El DNI debe estar entre 10.000.000 y 60.000.000.");
                    return;
                }
            }

            if (!pasaporteStr.isEmpty()) {
                if (pasaporteStr.length() != 9) {
                    mostrarError("El pasaporte debe tener 1 letra y 8 dígitos.");
                    return;
                }
                String numerosPasaporte = pasaporteStr.substring(1);
                long pasaporteVal = Long.parseLong(numerosPasaporte);
                if (pasaporteVal < 10000000 || pasaporteVal > 60000000) {
                    mostrarError("La porción numérica del pasaporte debe estar entre 10.000.000 y 60.000.000.");
                    return;
                }
            }

            String telLimpio = txtTelefono.getText().replaceAll("[^0-9]", "");
            if (telLimpio.length() <= 6) {
                mostrarError("El teléfono debe contener más de 6 dígitos numéricos.");
                return;
            }

            if (txtCp.getText().length() != 4) {
                mostrarError("El Código Postal debe tener exactamente 4 dígitos.");
                return;
            }

            // Mensaje de éxito si pasa las validaciones
            JOptionPane.showMessageDialog(this, "Todos los datos ingresados son correctos.", "Validación Exitosa", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Metodo auxiliar para lanzar  error
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de validación", JOptionPane.ERROR_MESSAGE);
    }
}