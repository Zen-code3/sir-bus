/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package basin;

import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Landing page of the application.
 * Shows the pharmacy image fitted to the window and buttons that lead to
 * login and registration pages.
 */
public class landingpage extends JFrame {

    private BackgroundPanel backgroundPanel;
    private JButton loginButton;
    private JButton registerButton;

    public landingpage() {
        initComponents();
    }

    /**
     * Initialise UI components for the landing page.
     * This method is intentionally simple and not managed by the GUI builder.
     */
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qualimed Pharmacy");

        // Panel that paints the background image scaled to the window size
        backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel();

        loginButton = new JButton("Login");
        registerButton = new JButton("Register");

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(backgroundPanel);

        // Wire button actions
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Loginpage().setVisible(true);
                dispose();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new registerpage().setVisible(true);
                dispose();
            }
        });

        setSize(1170, 670);
        setLocationRelativeTo(null); // center on screen
    }

    /**
     * Entry point so this frame can be used as the application's main class.
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new landingpage().setVisible(true);
            }
        });
    }

    /**
     * Panel that draws the background image scaled to its current size.
     */
    private static class BackgroundPanel extends JPanel {

        private final Image backgroundImage;

        public BackgroundPanel() {
            // The image is located under the "images" folder in the project root.
            // It is expected to be available on the classpath as "/images/front.png".
            Image img = null;
            try {
                ImageIcon icon = new ImageIcon(BackgroundPanel.class.getResource("/images/front.png"));
                img = icon.getImage();
            } catch (Exception ex) {
                // If the image cannot be loaded, keep img null – the panel will just paint empty background.
            }
            backgroundImage = img;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
}
