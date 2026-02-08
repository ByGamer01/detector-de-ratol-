package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

/**
 * Exercici 10: El detector de ratolí
 * Mostra les coordenades (X, Y) del punter en temps real
 * mentre l'usuari mou el ratolí sobre el panell.
 */
public class DetectorRatoli extends JFrame implements MouseMotionListener {

    // Etiqueta per mostrar les coordenades
    private JLabel etiquetaCoordenades;
    // Panell on es detecta el moviment
    private JPanel panellDetector;

    public DetectorRatoli() {
        // Configuració de la finestra
        this.setTitle("Detector de Ratolí - David");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Crear el panell gran i buit
        panellDetector = new JPanel();
        panellDetector.setBackground(Color.WHITE);
        // Connectem el listener al panell
        panellDetector.addMouseMotionListener(this);

        // Crear l'etiqueta a la part inferior
        etiquetaCoordenades = new JLabel("Mou el ratolí sobre el panell...");
        etiquetaCoordenades.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaCoordenades.setFont(new Font("Arial", Font.BOLD, 16));
        etiquetaCoordenades.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Afegir components a la finestra
        this.add(panellDetector, BorderLayout.CENTER);
        this.add(etiquetaCoordenades, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // Actualitzar l'etiqueta amb les coordenades actuals
        int x = e.getX();
        int y = e.getY();
        etiquetaCoordenades.setText("Coordenades: X=" + x + ", Y=" + y);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // També mostrem coordenades quan es fa drag
        int x = e.getX();
        int y = e.getY();
        etiquetaCoordenades.setText("Arrossegant: X=" + x + ", Y=" + y);
    }

    public static void main(String[] args) {
        new DetectorRatoli();
    }
}