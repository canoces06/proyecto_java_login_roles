package com.ejemplo.view;

import com.ejemplo.controller.LoginController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VentanaRegistro extends JDialog {
    private LoginController loginController;
    private JTextField txtEmail;
    private JPasswordField txtContrasena, txtConfirmContrasena;
    private JComboBox<String> cmbRol;
    private JButton btnRegistrar, btnCancelar;
    private JLabel lblEstado;
    private JFrame ventanaLogin;

    public VentanaRegistro(JFrame parent) {
        super(parent, "Registrarse", true);
        this.ventanaLogin = parent;
        this.loginController = new LoginController();
        inicializarUI();
    }

    private void inicializarUI() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(400, 380);
        setLocationRelativeTo(ventanaLogin);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de título
        JPanel panelTitulo = new JPanel();
        JLabel lblTitulo = new JLabel("Crear Nueva Cuenta");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panelTitulo.add(lblTitulo);

        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Información de la Cuenta"));

        // Email
        panelFormulario.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        // Contraseña
        panelFormulario.add(new JLabel("Contraseña (mín. 6 caracteres):"));
        txtContrasena = new JPasswordField();
        panelFormulario.add(txtContrasena);

        // Confirmar contraseña
        panelFormulario.add(new JLabel("Confirmar Contraseña:"));
        txtConfirmContrasena = new JPasswordField();
        panelFormulario.add(txtConfirmContrasena);

        // Rol
        panelFormulario.add(new JLabel("Rol:"));
        cmbRol = new JComboBox<>();
        cmbRol.addItem("usuario");
        cmbRol.addItem("admin");
        cmbRol.setSelectedItem("usuario");
        panelFormulario.add(cmbRol);

        // Label de estado
        lblEstado = new JLabel("");
        lblEstado.setForeground(Color.RED);
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 11));
        panelFormulario.add(lblEstado);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setPreferredSize(new Dimension(120, 35));
        btnRegistrar.addActionListener((ActionEvent e) -> registrarUsuario());

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(120, 35));
        btnCancelar.addActionListener((ActionEvent e) -> this.dispose());

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnCancelar);

        // Agregar paneles
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private void registrarUsuario() {
        String email = txtEmail.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        String confirmContrasena = new String(txtConfirmContrasena.getPassword());
        String rol = (String) cmbRol.getSelectedItem();

        // Validaciones
        if (email.isEmpty() || contrasena.isEmpty() || confirmContrasena.isEmpty()) {
            mostrarError("Por favor complete todos los campos");
            return;
        }

        if (!email.contains("@")) {
            mostrarError("Email inválido");
            return;
        }

        if (contrasena.length() < 6) {
            mostrarError("La contraseña debe tener mínimo 6 caracteres");
            return;
        }

        if (!contrasena.equals(confirmContrasena)) {
            mostrarError("Las contraseñas no coinciden");
            return;
        }

        // Registrar usuario
        boolean registro = loginController.registrarUsuario(email, contrasena, rol);
        if (registro) {
            JOptionPane.showMessageDialog(this,
                    "Registro exitoso. Ya puede iniciar sesión.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
        } else {
            mostrarError("No se pudo registrar el usuario. El email puede estar en uso.");
        }
    }

    private void mostrarError(String mensaje) {
        lblEstado.setText(mensaje);
        lblEstado.setForeground(Color.RED);
    }
}
