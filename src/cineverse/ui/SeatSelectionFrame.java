/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package cineverse.ui;

/**
 *
 * @author hritik-kumar
 */

import java.awt.*;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.swing.*;



public class SeatSelectionFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SeatSelectionFrame.class.getName());
    
    private JPanel seatGrid;
    private JLabel lblSelectedSeats;
    private JLabel lblTotal;
    private int movieId;
    private int showId;
    private String movieName;
    private String showTime;
    private double ticketPrice;

    private Set<String> selectedSeats = new LinkedHashSet<>();


    /**
     * Creates new form SeatSelectionFrame
     */
    
    public SeatSelectionFrame(
            int movieId,
            int showId,
            String movieName,
            String showTime,
            double ticketPrice) {

        initComponents();
        
        this.movieId = movieId;
        this.showId = showId;
        this.movieName = movieName;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;

        setTitle("CINEVERSE - Select Seats");

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );

        createSeatLayout();
    }
    
    
    private void updateSeatSummary() {

        if (selectedSeats.isEmpty()) {

            lblSelectedSeats.setText(
                "Selected Seats: None"
            );

        } else {

            lblSelectedSeats.setText(
                "Selected Seats: " + selectedSeats
            );
        }

        double total = selectedSeats.size() * ticketPrice;

        lblTotal.setText("Total: ₹" + total);
    }

    
    
    private void createSeatLayout() {

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(43, 43, 43));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        // Header
        JLabel title = new JLabel(
            "SELECT YOUR SEATS",
            SwingConstants.CENTER
        );

        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(43, 43, 43));

        btnBack.setText("Back");
        headerPanel.add(btnBack, BorderLayout.WEST);
        headerPanel.add(title, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center panel
        JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
        centerPanel.setBackground(new Color(43, 43, 43));

        // Screen
        JLabel screen = new JLabel(
            "SCREEN",
            SwingConstants.CENTER
        );

        screen.setFont(new Font("SansSerif", Font.BOLD, 18));
        screen.setForeground(Color.WHITE);
        screen.setBackground(new Color(90, 90, 90));
        screen.setOpaque(true);

        screen.setPreferredSize(new Dimension(600, 45));

        centerPanel.add(screen, BorderLayout.NORTH);

        // Seat grid
        seatGrid = new JPanel(new GridLayout(8, 10, 8, 8));
        seatGrid.setBackground(new Color(43, 43, 43));

        String[] rows = {
            "A", "B", "C", "D",
            "E", "F", "G", "H"
        };

        for (String row : rows) {

            for (int seatNumber = 1; seatNumber <= 10; seatNumber++) {

                String seatName = row + seatNumber;

                JButton seatButton = new JButton(seatName);

                seatButton.setFont(
                    new Font("SansSerif", Font.BOLD, 12)
                );

                seatButton.setForeground(Color.WHITE);
                seatButton.setBackground(new Color(49, 91, 71));

                seatButton.setFocusPainted(false);
                seatButton.setPreferredSize(
                    new Dimension(55, 38)
                );

                seatButton.addActionListener(e -> {

                    if (selectedSeats.contains(seatName)) {

                        selectedSeats.remove(seatName);

                        seatButton.setBackground(
                            new Color(49, 91, 71)
                        );

                    } else {

                        selectedSeats.add(seatName);

                        seatButton.setBackground(
                            new Color(198, 40, 40)
                        );
                    }

                    updateSeatSummary();
                });

                seatGrid.add(seatButton);
            }
        }

        centerPanel.add(seatGrid, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom summary
        JPanel bottomPanel = new JPanel(
            new GridLayout(3, 1, 5, 5)
        );

        bottomPanel.setBackground(new Color(43, 43, 43));

        lblSelectedSeats = new JLabel(
            "Selected Seats: None",
            SwingConstants.CENTER
        );

        lblSelectedSeats.setForeground(Color.WHITE);

        lblTotal = new JLabel(
            "Total: ₹0",
            SwingConstants.CENTER
        );

        lblTotal.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );

        lblTotal.setForeground(Color.WHITE);

        JButton btnContinue = new JButton("Continue");
        
        btnContinue.addActionListener(e -> {
            if (selectedSeats.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select at least one seat."
                );
                return;
            }

            CustomerDetailsFrame customerFrame =
                new CustomerDetailsFrame(
                    movieName,
                    showTime,
                    selectedSeats.toString(),
                    selectedSeats.size() * ticketPrice,
                    movieId,
                    showId,
                    ticketPrice
            );

            customerFrame.setVisible(true);
            this.dispose();
        });

        btnContinue.setBackground(new Color(198, 40, 40));
        btnContinue.setForeground(Color.WHITE);

        bottomPanel.add(lblSelectedSeats);
        bottomPanel.add(lblTotal);
        bottomPanel.add(btnContinue);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        revalidate();
        repaint();
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("CINEVERSE - Select Your Seats");
        setPreferredSize(new java.awt.Dimension(1200, 750));

        btnBack.setText("Back");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnBack)
                .addContainerGap(709, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(347, Short.MAX_VALUE)
                .addComponent(btnBack)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() ->
                new SeatSelectionFrame(
                1,          // movieId
                1,          // showId
                "Harry Potter",
                "10:00:00",
                180.0
        ).setVisible(true)
);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    // End of variables declaration//GEN-END:variables
}
