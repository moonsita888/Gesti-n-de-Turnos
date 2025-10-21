package com.view;

import javax.swing.*;
import java.awt.*;

/**
 * Vista (interfaz gráfica) del sistema de turnos.
 * No contiene lógica, solo componentes y estructura.
 */
public class TurneroView extends JFrame {
    // Campos de formulario
    public JTextField txtId = new JTextField(10);
    public JTextField txtNombre = new JTextField(10);
    public JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"NORMAL", "URGENTE"});

    // Botones
    public JButton btnAgregar = new JButton("Agregar");
    public JButton btnAtender = new JButton("Atender Siguiente");
    public JButton btnVer = new JButton("Ver Siguiente");
    // Panel de métricas (abajo del log)
    public JLabel lblTotal = new JLabel("Atendidos: 0");
    public JLabel lblNormal = new JLabel("Normales: 0");
    public JLabel lblUrgente = new JLabel("Urgentes: 0");


    // Áreas de visualización
    public JTextArea areaCola = new JTextArea(8, 25);
    public JTextArea areaPila = new JTextArea(8, 25);
    public JTextArea areaLog = new JTextArea(6, 50);

    public TurneroView() {
        super("Sistema de Turnos - Legislación Comercial");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior (formulario)
        JPanel panelForm = new JPanel(new GridLayout(2, 4, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Registrar Cliente"));
        panelForm.add(new JLabel("ID:"));
        panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(txtNombre);
        panelForm.add(new JLabel("Tipo de atención:"));
        panelForm.add(cmbTipo);
        panelForm.add(btnAgregar);
        panelForm.add(btnAtender);
        panelForm.add(btnVer);
        add(panelForm, BorderLayout.NORTH);

        // Panel central (listas)
        JPanel panelListas = new JPanel(new GridLayout(1, 2, 10, 10));
        panelListas.setBorder(BorderFactory.createTitledBorder("Estructuras (LinkedList)"));
        areaCola.setEditable(false);
        areaPila.setEditable(false);
        panelListas.add(new JScrollPane(areaCola));
        panelListas.add(new JScrollPane(areaPila));
        add(panelListas, BorderLayout.CENTER);

        // Panel inferior (log)
        JPanel panelLog = new JPanel(new BorderLayout());
        panelLog.setBorder(BorderFactory.createTitledBorder("Historial de acciones"));
        areaLog.setEditable(false);
        panelLog.add(new JScrollPane(areaLog), BorderLayout.CENTER);
        add(panelLog, BorderLayout.SOUTH);
        // Panel de métricas (abajo del log)
// Panel de métricas (abajo del log)
        JPanel panelMetrica = new JPanel(new GridLayout(1, 3));
        panelMetrica.setBorder(BorderFactory.createTitledBorder("Indicadores"));
        panelMetrica.add(lblTotal);
        panelMetrica.add(lblNormal);
        panelMetrica.add(lblUrgente);
        panelLog.add(panelMetrica, BorderLayout.SOUTH);


// Hacerlos accesibles para el controlador
        lblTotal.setName("lblTotal");
        lblNormal.setName("lblNormal");
        lblUrgente.setName("lblUrgente");


    }
}