package kiosksystem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class SplashScreen extends JFrame implements ActionListener {

    private JLabel backgroundImage;
    private JProgressBar progressBar;
    private Timer timer;

    public SplashScreen() {
        initialize();
    }

    private void initialize() {
        // Set icon for the window
        try {
            BufferedImage image1 = ImageIO.read(new File("C:\\Users\\eshal\\Downloads\\kiosk_icon.png")); // Optional
            ImageIcon icon1 = new ImageIcon(image1);
            this.setIconImage(icon1.getImage());
        } catch (IOException iOException) {
            System.err.println("Error loading image: " + iOException.getMessage());
        }

        setTitle("Kiosk System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 450);
        setLocationRelativeTo(null); // Center the window
        setResizable(false);
        getContentPane().setBackground(Color.decode("#836953"));
        setLayout(new BorderLayout());

        // ✅ Load and scale animated GIF using HTML to zoom out
        String gifPath = "C:\\Users\\eshal\\Downloads\\cartt.gif"; // Adjust as needed
        String html = "<html><body><center><img src='file:" + gifPath + "' width='437' height='400'></center></body></html>";
        backgroundImage = new JLabel(html, JLabel.CENTER);
        add(backgroundImage, BorderLayout.CENTER);

        // Progress bar setup
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setBorderPainted(false);
        progressBar.setForeground(Color.decode("#836953"));
        progressBar.setBackground(Color.decode("#4c3228"));
        add(progressBar, BorderLayout.SOUTH);

        // Timer to simulate loading
        timer = new Timer(50, this);
        timer.start();

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int value = progressBar.getValue();
        if (value < 100) {
            progressBar.setValue(value + 1);
        } else {
            timer.stop();
            new LoginSignupFrame().setVisible(true); // Launch main login/signup frame
            dispose(); // Close splash screen
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SplashScreen());
    }
}
