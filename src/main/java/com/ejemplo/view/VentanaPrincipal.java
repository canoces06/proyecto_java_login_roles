package com.ejemplo.view;

import com.ejemplo.controller.FuncionarioController;
import com.ejemplo.model.Funcionario;
import com.ejemplo.model.Genero;
import com.ejemplo.model.TipoIdentificacion;
import com.ejemplo.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private FuncionarioController controller;
    private JTable tableFuncionarios;
    private DefaultTableModel modeloTabla;
    
    private JTextField txtDocumento, txtNombres, txtApellidos, txtCorreo;
    private JComboBox<String> cmbTipoIdentificacion, cmbGenero;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnSalir;
    private int idSeleccionado = -1;
    private List<TipoIdentificacion> tiposIdentificacion;
    private List<Genero> generos;
    private Usuario usuarioAutenticado;

    public VentanaPrincipal() {
        this(null);
    }

    public VentanaPrincipal(Usuario usuario) {
        this.usuarioAutenticado = usuario;
        controller = new FuncionarioController();
        inicializarUI();
    }

    private void inicializarUI() {
        if (usuarioAutenticado != null) {
            setTitle("Gestión de Funcionarios - Rol: " + usuarioAutenticado.getRol() + " (" + usuarioAutenticado.getEmail() + ")");
        } else {
            setTitle("Gestión de Funcionarios");
        }
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        
        // Si es usuario (no admin), mostrar panel de acceso denegado
        if (usuarioAutenticado != null && !usuarioAutenticado.isAdmin()) {
            JPanel panelAccesoDenegado = crearPanelAccesoDenegado();
            panelPrincipal.add(panelAccesoDenegado, BorderLayout.CENTER);
        } else {
            // Si es admin, mostrar paneles normales
            JPanel panelFormulario = crearPanelFormulario();
            JPanel panelTabla = crearPanelTabla();
            
            panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
            panelPrincipal.add(panelTabla, BorderLayout.CENTER);
            
            cargarFuncionarios();
        }
        
        panelPrincipal.add(crearPanelInferior(), BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }

    private JPanel crearPanelAccesoDenegado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel lblMensaje = new JLabel("Acceso Denegado");
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 32));
        lblMensaje.setHorizontalAlignment(JLabel.CENTER);
        lblMensaje.setForeground(new Color(200, 50, 50));

        JLabel lblDescripcion = new JLabel(
                "<html><center>Tu cuenta es de tipo 'Usuario' y no tienes permisos para acceder a la gestión de funcionarios.<br>" +
                "Solo los administradores pueden ver y modificar esta información.<br><br>" +
                "Contacta al administrador si crees que esto es un error.</center></html>"
        );
        lblDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        lblDescripcion.setHorizontalAlignment(JLabel.CENTER);

        panel.add(lblMensaje, BorderLayout.NORTH);
        panel.add(lblDescripcion, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 4, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Formulario de Funcionario"));
        panel.setPreferredSize(new Dimension(0, 150));

        panel.add(new JLabel("Documento:"));
        txtDocumento = new JTextField();
        panel.add(txtDocumento);

        panel.add(new JLabel("Nombres:"));
        txtNombres = new JTextField();
        panel.add(txtNombres);

        panel.add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        panel.add(txtApellidos);

        panel.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        panel.add(txtCorreo);

        panel.add(new JLabel("Tipo de Identificación:"));
        cmbTipoIdentificacion = new JComboBox<>();
        cargarTiposIdentificacion();
        panel.add(cmbTipoIdentificacion);

        panel.add(new JLabel("Género:"));
        cmbGenero = new JComboBox<>();
        cargarGeneros();
        panel.add(cmbGenero);

        btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarFuncionario());
        panel.add(btnAgregar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> actualizarFuncionario());
        panel.add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarFuncionario());
        panel.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panel.add(btnLimpiar);

        return panel;
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> salirSistema());
        panel.add(btnSalir);
        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Lista de Funcionarios"));

        modeloTabla = new DefaultTableModel();
        modeloTabla.setColumnIdentifiers(new String[]{"ID", "Documento", "Nombres", "Apellidos", "Correo", "Tipo ID", "Género"});
        tableFuncionarios = new JTable(modeloTabla);
        tableFuncionarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        
        tableFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) { // Evita que el evento se dispare dos veces
                seleccionarFila();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableFuncionarios);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void cargarFuncionarios() {
        modeloTabla.setRowCount(0);
        List<Funcionario> funcionarios = controller.listarFuncionarios();
        for (Funcionario f : funcionarios) {
            String tipoId = obtenerNombreTipoIdentificacion(f.getIdTipoIdentificacion());
            String generoNombre = obtenerNombreGenero(f.getIdGenero());
            
            modeloTabla.addRow(new Object[]{
                f.getId(),
                f.getDocumento(),
                f.getNombres(),
                f.getApellidos(),
                f.getCorreo(),
                tipoId,
                generoNombre
            });
        }
    }

    private void cargarTiposIdentificacion() {
        tiposIdentificacion = controller.listarTiposIdentificacion();
        for (TipoIdentificacion tipo : tiposIdentificacion) {
            cmbTipoIdentificacion.addItem(tipo.getNombre());
        }
    }

    private void cargarGeneros() {
        generos = controller.listarGeneros();
        for (Genero genero : generos) {
            cmbGenero.addItem(genero.getNombre());
        }
    }

    private String obtenerNombreTipoIdentificacion(int id) {
        for (TipoIdentificacion tipo : tiposIdentificacion) {
            if (tipo.getId() == id) {
                return tipo.getNombre();
            }
        }
        return "N/A";
    }

    private String obtenerNombreGenero(int id) {
        for (Genero genero : generos) {
            if (genero.getId() == id) {
                return genero.getNombre();
            }
        }
        return "N/A";
    }

    private void agregarFuncionario() {
        if (validarFormulario()) {
            int idTipoIdentificacion = tiposIdentificacion.get(cmbTipoIdentificacion.getSelectedIndex()).getId();
            int idGenero = generos.get(cmbGenero.getSelectedIndex()).getId();
            
            Funcionario f = new Funcionario(
                txtDocumento.getText(),
                txtNombres.getText(),
                txtApellidos.getText(),
                txtCorreo.getText(),
                idTipoIdentificacion,
                idGenero
            );
            
            if (controller.crearFuncionario(f)) {
                JOptionPane.showMessageDialog(this, "Funcionario agregado exitosamente");
                limpiarFormulario();
                cargarFuncionarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar funcionario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarFuncionario() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un funcionario de la tabla", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (validarFormulario()) {
            int idTipoIdentificacion = tiposIdentificacion.get(cmbTipoIdentificacion.getSelectedIndex()).getId();
            int idGenero = generos.get(cmbGenero.getSelectedIndex()).getId();
            
            Funcionario f = new Funcionario(
                txtDocumento.getText(),
                txtNombres.getText(),
                txtApellidos.getText(),
                txtCorreo.getText(),
                idTipoIdentificacion,
                idGenero
            );
            f.setId(idSeleccionado);
            
            if (controller.actualizarFuncionario(f)) {
                JOptionPane.showMessageDialog(this, "Funcionario actualizado exitosamente");
                limpiarFormulario();
                cargarFuncionarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar funcionario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarFuncionario() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un funcionario", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (controller.eliminarFuncionario(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Funcionario eliminado exitosamente");
                limpiarFormulario();
                cargarFuncionarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar funcionario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void seleccionarFila() {
        int filaSeleccionada = tableFuncionarios.getSelectedRow();
        if (filaSeleccionada >= 0) {
            idSeleccionado = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            txtDocumento.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
            txtNombres.setText(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
            txtApellidos.setText(modeloTabla.getValueAt(filaSeleccionada, 3).toString());
            txtCorreo.setText(modeloTabla.getValueAt(filaSeleccionada, 4).toString());
            
            
            String tipoId = modeloTabla.getValueAt(filaSeleccionada, 5).toString();
            String generoNombre = modeloTabla.getValueAt(filaSeleccionada, 6).toString();
            
            for (int i = 0; i < cmbTipoIdentificacion.getItemCount(); i++) {
                if (cmbTipoIdentificacion.getItemAt(i).equals(tipoId)) {
                    cmbTipoIdentificacion.setSelectedIndex(i);
                    break;
                }
            }
            
            for (int i = 0; i < cmbGenero.getItemCount(); i++) {
                if (cmbGenero.getItemAt(i).equals(generoNombre)) {
                    cmbGenero.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void limpiarFormulario() {
        txtDocumento.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtCorreo.setText("");
        if (cmbTipoIdentificacion.getItemCount() > 0) {
            cmbTipoIdentificacion.setSelectedIndex(0);
        }
        if (cmbGenero.getItemCount() > 0) {
            cmbGenero.setSelectedIndex(0);
        }
        idSeleccionado = -1;
        tableFuncionarios.clearSelection();
    }

    private boolean validarFormulario() {
        /* if (txtDocumento.getText().trim().isEmpty() || 
            txtNombres.getText().trim().isEmpty() || 
            txtApellidos.getText().trim().isEmpty() 
            /* txtCorreo.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return false; */
        //profe las líneas arriba las comenté porque el campo correo no es obligatorio en la base de datos, entonces para que tenga mas sentido la validación, lo que hice fue comentar la validación del campo correo, pero si se quisiera validar el campo correo, se podría descomentar el bloque de código.
        
        if (cmbTipoIdentificacion.getSelectedIndex() < 0 || cmbGenero.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un tipo de identificación y un género", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }

    private void salirSistema() {
        this.dispose();
        SwingUtilities.invokeLater(() -> {
            VentanaLogin login = new VentanaLogin();
            login.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}