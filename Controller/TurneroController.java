package com.controller;

import com.model.Cliente;
import com.model.TurneroModel;
import com.view.TurneroView;

import javax.swing.*;

/**
 * Controlador que conecta la vista con el modelo.
 */
public class TurneroController {
    private TurneroModel modelo;
    private TurneroView vista;

    public TurneroController(TurneroModel modelo, TurneroView vista) {
        this.modelo = modelo;
        this.vista = vista;
        inicializarEventos();
        actualizarListas();
    }

    private void inicializarEventos() {
        vista.btnAgregar.addActionListener(e -> agregarCliente());
        vista.btnAtender.addActionListener(e -> atenderCliente());
        vista.btnVer.addActionListener(e -> verSiguiente());
    }

    private void agregarCliente() {
        String id = vista.txtId.getText().trim();
        String nombre = vista.txtNombre.getText().trim();
        String tipo = vista.cmbTipo.getSelectedItem().toString();

        if (id.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos.");
            return;
        }

        Cliente nuevo = new Cliente(id, nombre, tipo);
        modelo.agregarCliente(nuevo);
        vista.areaLog.append("Cliente agregado: " + nuevo + "\n");
        actualizarListas();

        vista.txtId.setText("");
        vista.txtNombre.setText("");
    }

    private void atenderCliente() {
        Cliente atendido = modelo.atenderSiguiente();
        if (atendido != null) {
            vista.areaLog.append("Atendido: " + atendido + "\n");
        } else {
            vista.areaLog.append("No hay clientes para atender.\n");
        }
        actualizarListas();
        actualizarMetrica();

    }

    private void actualizarMetrica() {
        vista.lblTotal.setText("Atendidos: " + modelo.getAtendidosTotales());
        vista.lblNormal.setText("Normales: " + modelo.getAtendidosNormal());
        vista.lblUrgente.setText("Urgentes: " + modelo.getAtendidosUrgente());
    }



    private void verSiguiente() {
        Cliente siguiente = modelo.verSiguiente();
        if (siguiente != null) {
            JOptionPane.showMessageDialog(vista, "Siguiente cliente:\n" + siguiente);
        } else {
            JOptionPane.showMessageDialog(vista, "No hay clientes en espera.");
        }
    }

    private void actualizarListas() {
        StringBuilder sbCola = new StringBuilder("Cola NORMAL:\n");
        for (Cliente c : modelo.getColaNormal()) {
            sbCola.append("- ").append(c).append("\n");
        }

        StringBuilder sbPila = new StringBuilder("Pila URGENTE (tope primero):\n");
        for (Cliente c : modelo.getPilaUrgente()) {
            sbPila.append("- ").append(c).append("\n");
        }

        vista.areaCola.setText(sbCola.toString());
        vista.areaPila.setText(sbPila.toString());

    }
}