package org.upiiz.vista;

import org.upiiz.controlador.Controlador;
import org.upiiz.modelo.Elemento;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private Controlador controlador;

    // Componentes de la tabla
    private JTable tablaElementos;
    private DefaultTableModel modeloTabla;

    // Campos de texto
    private JTextField txtNombre;
    private JTextField txtCiudad;
    private JTextField txtPais;
    private JTextField txtCodigo;
    private JTextField txtBuscar;

    // Botones
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnCancelar;
    private JButton btnBuscar;
    private JButton btnRefrescar;

    public VentanaPrincipal() {
        setTitle("CRUD API - Gestión de Elementos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Panel superior (búsqueda)
        panelPrincipal.add(crearPanelBusqueda(), BorderLayout.NORTH);

        // Panel central (tabla)
        panelPrincipal.add(crearPanelTabla(), BorderLayout.CENTER);

        // Panel inferior (formulario y botones)
        panelPrincipal.add(crearPanelFormulario(), BorderLayout.SOUTH);

        add(panelPrincipal);

        // Estado inicial de los botones
        setearEstadoInicial();
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(new JLabel("Buscar por ID:"));
        txtBuscar = new JTextField(10);
        panel.add(txtBuscar);
        btnBuscar = new JButton("Buscar");
        panel.add(btnBuscar);
        btnRefrescar = new JButton("Refrescar Lista");
        panel.add(btnRefrescar);
        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());

        // Crear modelo de tabla no editable
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Añadir columnas
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Ciudad");
        modeloTabla.addColumn("País");
        modeloTabla.addColumn("Código");

        tablaElementos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaElementos);
        scrollPane.setPreferredSize(new Dimension(850, 300));

        panel.add(scrollPane, BorderLayout.CENTER);

        // Añadir listener para selección en tabla
        tablaElementos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarElementoSeleccionado();
            }
        });

        return panel;
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new BorderLayout());

        // Panel del formulario
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Elemento"));

        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Ciudad:"));
        txtCiudad = new JTextField();
        panelForm.add(txtCiudad);

        panelForm.add(new JLabel("País:"));
        txtPais = new JTextField();
        panelForm.add(txtPais);

        panelForm.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        panelForm.add(txtCodigo);

        panel.add(panelForm, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCancelar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    private void cargarElementoSeleccionado() {
        int filaSeleccionada = tablaElementos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            txtNombre.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
            txtCiudad.setText(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
            txtPais.setText(modeloTabla.getValueAt(filaSeleccionada, 3).toString());
            txtCodigo.setText(modeloTabla.getValueAt(filaSeleccionada, 4).toString());

            btnActualizar.setEnabled(true);
            btnEliminar.setEnabled(true);
            btnGuardar.setEnabled(false);
        }
    }

    private void setearEstadoInicial() {
        txtNombre.setText("");
        txtCiudad.setText("");
        txtPais.setText("");
        txtCodigo.setText("");

        btnGuardar.setEnabled(false);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnNuevo.setEnabled(true);
    }

    // Métodos para interactuar con el controlador
    public void setControlador(Controlador controlador) {
        this.controlador = controlador;

        // Asignar listeners
        btnNuevo.addActionListener(e -> controlador.nuevoElemento());
        btnGuardar.addActionListener(e -> controlador.guardarElemento());
        btnActualizar.addActionListener(e -> controlador.actualizarElemento());
        btnEliminar.addActionListener(e -> controlador.eliminarElemento());
        btnCancelar.addActionListener(e -> controlador.cancelar());
        btnBuscar.addActionListener(e -> controlador.buscarElemento());
        btnRefrescar.addActionListener(e -> controlador.refrescarLista());
    }

    // Getters para obtener datos del formulario
    public String getNombre() { return txtNombre.getText(); }
    public String getCiudad() { return txtCiudad.getText(); }
    public String getPais() { return txtPais.getText(); }
    public String getCodigo() { return txtCodigo.getText(); }
    public String getIdBusqueda() { return txtBuscar.getText(); }

    public Long getIdSeleccionado() {
        int fila = tablaElementos.getSelectedRow();
        if (fila >= 0) {
            return Long.parseLong(modeloTabla.getValueAt(fila, 0).toString());
        }
        return null;
    }

    // Métodos para actualizar la vista
    public void mostrarElementos(List<Elemento> elementos) {
        modeloTabla.setRowCount(0);
        for (Elemento e : elementos) {
            modeloTabla.addRow(new Object[]{
                    e.getId(),
                    e.getNombre(),
                    e.getCiudad(),
                    e.getPais(),
                    e.getCodigo()
            });
        }
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtCiudad.setText("");
        txtPais.setText("");
        txtCodigo.setText("");
        txtBuscar.setText("");
        tablaElementos.clearSelection();
    }

    public void habilitarNuevo() {
        setearEstadoInicial();
    }

    public void habilitarGuardar() {
        btnGuardar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnNuevo.setEnabled(true);
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }
}