package org.upiiz.controlador;

import org.upiiz.modelo.Elemento;
import org.upiiz.modelo.dao.ElementoDAO;
import org.upiiz.vista.VentanaPrincipal;

import javax.swing.*;
import java.util.List;

public class Controlador {
    private VentanaPrincipal vista;
    private ElementoDAO dao;
    private Elemento elementoEnEdicion;

    public Controlador(VentanaPrincipal vista) {
        this.vista = vista;
        this.dao = new ElementoDAO();
        this.elementoEnEdicion = null;

        // Cargar datos iniciales
        refrescarLista();
    }

    public void nuevoElemento() {
        elementoEnEdicion = null;
        vista.limpiarFormulario();
        vista.habilitarGuardar();
    }

    public void guardarElemento() {
        try {
            // Validar campos
            if (!validarCampos()) {
                return;
            }

            // Crear nuevo elemento
            Elemento nuevo = new Elemento(
                    vista.getNombre(),
                    vista.getCiudad(),
                    vista.getPais(),
                    vista.getCodigo()
            );

            // Llamar al DAO para crear
            Elemento creado = dao.crear(nuevo);

            if (creado != null && creado.getId() != null) {
                vista.mostrarMensaje("Elemento guardado con ID: " + creado.getId(),
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                refrescarLista();
                vista.limpiarFormulario();
                vista.habilitarNuevo();
            } else {
                vista.mostrarMensaje("Error al guardar el elemento",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            vista.mostrarMensaje("Error al conectar con la API: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarElemento() {
        try {
            Long id = vista.getIdSeleccionado();
            if (id == null) {
                vista.mostrarMensaje("Debe seleccionar un elemento de la tabla",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!validarCampos()) {
                return;
            }

            // Crear elemento con los datos actualizados
            Elemento actualizado = new Elemento(
                    vista.getNombre(),
                    vista.getCiudad(),
                    vista.getPais(),
                    vista.getCodigo()
            );
            actualizado.setId(id);

            // Llamar al DAO para actualizar
            Elemento resultado = dao.actualizar(id, actualizado);

            if (resultado != null) {
                vista.mostrarMensaje("Elemento actualizado correctamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                refrescarLista();
                vista.limpiarFormulario();
                vista.habilitarNuevo();
            }
        } catch (Exception e) {
            vista.mostrarMensaje("Error al actualizar: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void eliminarElemento() {
        try {
            Long id = vista.getIdSeleccionado();
            if (id == null) {
                vista.mostrarMensaje("Debe seleccionar un elemento de la tabla",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(vista,
                    "¿Está seguro de eliminar el elemento?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                boolean eliminado = dao.eliminar(id);
                if (eliminado) {
                    vista.mostrarMensaje("Elemento eliminado correctamente",
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    refrescarLista();
                    vista.limpiarFormulario();
                    vista.habilitarNuevo();
                }
            }
        } catch (Exception e) {
            vista.mostrarMensaje("Error al eliminar: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void buscarElemento() {
        try {
            String idTexto = vista.getIdBusqueda();
            if (idTexto == null || idTexto.trim().isEmpty()) {
                vista.mostrarMensaje("Debe ingresar un ID para buscar",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Long id = Long.parseLong(idTexto);
            Elemento elemento = dao.obtenerPorId(id);

            if (elemento != null) {
                // Mostrar en el formulario
                vista.limpiarFormulario();
                // Aquí deberías tener métodos para setear los valores en el formulario
                // Por ahora solo mostramos un mensaje
                vista.mostrarMensaje("Elemento encontrado:\n" + elemento,
                        "Resultado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                vista.mostrarMensaje("No se encontró elemento con ID: " + id,
                        "No encontrado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("El ID debe ser un número válido",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            vista.mostrarMensaje("Error al buscar: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refrescarLista() {
        try {
            List<Elemento> elementos = dao.obtenerTodos();
            vista.mostrarElementos(elementos);
        } catch (Exception e) {
            vista.mostrarMensaje("Error al cargar la lista: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void cancelar() {
        vista.limpiarFormulario();
        vista.habilitarNuevo();
        elementoEnEdicion = null;
    }

    private boolean validarCampos() {
        if (vista.getNombre().trim().isEmpty()) {
            vista.mostrarMensaje("El campo Nombre es obligatorio",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (vista.getCiudad().trim().isEmpty()) {
            vista.mostrarMensaje("El campo Ciudad es obligatorio",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (vista.getPais().trim().isEmpty()) {
            vista.mostrarMensaje("El campo País es obligatorio",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (vista.getCodigo().trim().isEmpty()) {
            vista.mostrarMensaje("El campo Código es obligatorio",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}