package com.carreras.view;

import com.carreras.controller.CaballoController;
import com.carreras.controller.CarreraController;
import com.carreras.controller.JugadorController;
import com.carreras.dto.CaballoDTO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private JugadorController jugadorController;
    private CaballoController caballoController;
    private CarreraController carreraController;

    private JTextField txtNombre;
    private JTextField txtMail;
    private JComboBox<String> comboCaballos;

    public VentanaPrincipal() {

        jugadorController = new JugadorController();
        caballoController = new CaballoController();
        carreraController = new CarreraController();

        setTitle("Carrera de Caballos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(8, 1, 10, 10));

        txtNombre = new JTextField();
        txtMail = new JTextField();

        comboCaballos = new JComboBox<>();

        cargarCaballos();

        JButton btnRegistrar = new JButton("Registrar Jugador");

        JButton btnSeleccionarCaballo = new JButton("Seleccionar Caballo");

        JButton btnCrearCaballo = new JButton("Crear Caballo Nuevo");

        panel.add(new JLabel("Nombre del jugador:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Mail:"));
        panel.add(txtMail);

        panel.add(new JLabel("Elegir caballo:"));
        panel.add(comboCaballos);

        panel.add(btnRegistrar);

        panel.add(btnSeleccionarCaballo);

        panel.add(btnCrearCaballo);

        add(panel);

        btnRegistrar.addActionListener(e -> registrarJugador());

        btnSeleccionarCaballo.addActionListener(e -> seleccionarCaballo());

        btnCrearCaballo.addActionListener(e -> abrirCrearCaballo());
    }

    private void cargarCaballos() {

        comboCaballos.removeAllItems();

        List<CaballoDTO> caballos = caballoController.listarCaballos();

        for (CaballoDTO caballo : caballos) {

            comboCaballos.addItem(caballo.getNombre());
        }
    }

    private void registrarJugador() {

        String nombre = txtNombre.getText();

        String mail = txtMail.getText();

        if (nombre.isEmpty() || mail.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Complete nombre y mail"
            );

            return;
        }

        jugadorController.crearJugador(nombre, mail);

        JOptionPane.showMessageDialog(
                this,
                "Jugador registrado correctamente"
        );
    }

    private void seleccionarCaballo() {

        String mail = txtMail.getText();

        String nombreCaballo =
                (String) comboCaballos.getSelectedItem();

        if (nombreCaballo == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un caballo"
            );

            return;
        }

        jugadorController.seleccionarCaballo(
                mail,
                caballoController.obtenerCaballo(nombreCaballo)
        );

        JOptionPane.showMessageDialog(
                this,
                "Caballo seleccionado: " + nombreCaballo
        );
    }

    private void abrirCrearCaballo() {

        String nombre = JOptionPane.showInputDialog(
                this,
                "Nombre del caballo:"
        );

        String velocidad = JOptionPane.showInputDialog(
                this,
                "Velocidad Base:"
        );

        String resistencia = JOptionPane.showInputDialog(
                this,
                "Resistencia:"
        );

        String perfil = JOptionPane.showInputDialog(
                this,
                "Perfil (VELOZ, RESISTENTE, EQUILIBRADO):"
        );

        try {

            caballoController.crearCaballo(
                    nombre,
                    Double.parseDouble(velocidad),
                    Double.parseDouble(resistencia),
                    perfil
            );

            cargarCaballos();

            JOptionPane.showMessageDialog(
                    this,
                    "Caballo creado correctamente"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al crear caballo"
            );
        }
    }
}