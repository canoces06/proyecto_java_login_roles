package com.ejemplo.view;

import com.ejemplo.controller.LoginController;
import com.ejemplo.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class VentanaLogin extends JFrame {
    private LoginController loginController;
    private JTextField txtEmail;
    private JPasswordField txtContrasena;
    private JButton btnIngresar, btnRegistro;
    private JLabel lblEstado;
    private boolean loginExitoso = false;
    private Usuario usuarioAutenticado = null;

    public VentanaLogin() {
        loginController = new LoginController();
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Sistema de Funcionarios - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de título
        JPanel panelTitulo = new JPanel();
        JLabel lblTitulo = new JLabel("Inicie Sesión");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        panelTitulo.add(lblTitulo);

        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 15));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Credenciales"));

        // Email
        panelFormulario.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        txtEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ingresarSistema();
                }
            }
        });
        panelFormulario.add(txtEmail);

        // Contraseña
        panelFormulario.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        txtContrasena.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ingresarSistema();
                }
            }
        });
        panelFormulario.add(txtContrasena);

        // Label de estado
        lblEstado = new JLabel("");
        lblEstado.setForeground(Color.RED);
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 11));
        panelFormulario.add(lblEstado);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setPreferredSize(new Dimension(120, 35));
        btnIngresar.addActionListener((ActionEvent e) -> ingresarSistema());

        btnRegistro = new JButton("Registrarse");
        btnRegistro.setPreferredSize(new Dimension(120, 35));
        btnRegistro.addActionListener((ActionEvent e) -> abrirRegistro());

        panelBotones.add(btnIngresar);
        panelBotones.add(btnRegistro);

        // Agregar paneles al principal
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private void ingresarSistema() {
        String email = txtEmail.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (email.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Por favor complete todos los campos");
            return;
        }

        usuarioAutenticado = loginController.autenticar(email, contrasena);
        if (usuarioAutenticado != null) {
            loginExitoso = true;
            System.out.println("Usuario autenticado: " + usuarioAutenticado.getEmail() + " (Rol: " + usuarioAutenticado.getRol() + ")");
            abrirVentanaPrincipal();
            this.dispose();
        } else {
            mostrarError("Email o contraseña incorrectos");
            txtContrasena.setText("");
            txtEmail.requestFocus();
        }
    }

    private void abrirVentanaPrincipal() {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(usuarioAutenticado);
            ventana.setVisible(true);
        });
    }

    private void abrirRegistro() {
        VentanaRegistro ventanaRegistro = new VentanaRegistro(this);
        ventanaRegistro.setVisible(true);
    }

    private void mostrarError(String mensaje) {
        lblEstado.setText(mensaje);
        lblEstado.setForeground(Color.RED);
    }

    public boolean isLoginExitoso() {
        return loginExitoso;
    }

    public Usuario getUsuarioAutenticado() {
        return usuarioAutenticado;
    }
}
