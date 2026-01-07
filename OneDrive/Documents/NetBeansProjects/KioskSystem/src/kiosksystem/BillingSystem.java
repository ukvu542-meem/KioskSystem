/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kiosksystem;

/**
 *
 * @author eshal
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.print.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class BillingSystem extends JFrame {

    private JTextArea receiptArea;
    private JButton printButton;

    public BillingSystem() {
        try {
            BufferedImage image1 = ImageIO.read(new File("C:\\Users\\eshal\\Downloads\\IMG_3412.JPG"));
            ImageIcon icon1 = new ImageIcon(image1);
            this.setIconImage(icon1.getImage());
        } catch (IOException iOException) {
            System.err.println("Error loading image: " + iOException.getMessage());
        }
        setTitle("Billing System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);

        // Set background color
        Color backgroundColor = Color.decode("#BE7A9D");
        getContentPane().setBackground(backgroundColor);

        // Initialize components
        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setBackground(backgroundColor); // Set the same background color for the text area
        receiptArea.setForeground(Color.WHITE); // Set text color to white for better visibility

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.getViewport().setBackground(backgroundColor); // Set the same background color for the scroll pane
        scrollPane.setBackground(backgroundColor);

        printButton = new JButton("Print Receipt");
        printButton.setBackground(backgroundColor); // Set the same background color for the button
        printButton.setForeground(Color.WHITE); // Set text color to white for better visibility
        printButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                printReceipt();
            }
        });

        // Create panel for components
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false); // Make panel background transparent to show frame background color

        // Add components to panel
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(printButton, BorderLayout.SOUTH);

        // Add panel to frame
        add(panel);

        setVisible(true);
    }

    public void processPurchase(String receipt) {
        receiptArea.setText(receipt);
    }

    private void printReceipt() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Print Receipt");

        job.setPrintable(new Printable() {
            public int print(Graphics pg, PageFormat pf, int pageNum) {
                if (pageNum > 0) {
                    return Printable.NO_SUCH_PAGE;
                }

                Graphics2D g2 = (Graphics2D) pg;
                g2.translate(pf.getImageableX(), pf.getImageableY());
                receiptArea.printAll(pg);

                return Printable.PAGE_EXISTS;
            }
        });

        boolean doPrint = job.printDialog();
        if (doPrint) {
            try {
                job.print();
            } catch (PrinterException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new BillingSystem();
    }
}
