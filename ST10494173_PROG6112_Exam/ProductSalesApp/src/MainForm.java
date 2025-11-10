/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class MainForm extends JFrame {
    private JTextArea txtReport;
    private JButton btnLoad, btnSave, btnClear;
    private JSpinner spLimit;
    private JLabel lblYearsProcessed;

    // The dataset from the screenshot:
    // YEAR 1: 300, 150, 700
    // YEAR 2: 250, 200, 600
    private final int[][] sampleData = {
        {300, 150, 700},
        {250, 200, 600}
    };

    private final ProductSales calc = new ProductSales();

    public MainForm() {
        setTitle("Product Sales Report");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        txtReport = new JTextArea(12, 38);
        txtReport.setEditable(false);
        txtReport.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtReport);

        btnLoad = new JButton("Load Product Data");
        btnSave = new JButton("Save Product Data");
        btnClear = new JButton("Clear");

        spLimit = new JSpinner(new SpinnerNumberModel(300, 0, 1000000, 50));
        lblYearsProcessed = new JLabel("Years processed: 0");

        // Panel for top controls
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Sales limit:"));
        topPanel.add(spLimit);
        topPanel.add(btnLoad);
        topPanel.add(btnSave);
        topPanel.add(btnClear);
        topPanel.add(lblYearsProcessed);

        setLayout(new BorderLayout(8, 8));
        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Menus
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem miExit = new JMenuItem("Exit");
        file.add(miExit);

        JMenu tools = new JMenu("Tools");
        JMenuItem miLoad = new JMenuItem("Load Product Data");
        JMenuItem miSave = new JMenuItem("Save Product Data");
        JMenuItem miClear = new JMenuItem("Clear");
        tools.add(miLoad);
        tools.add(miSave);
        tools.add(miClear);

        menuBar.add(file);
        menuBar.add(tools);
        setJMenuBar(menuBar);

        // Action listeners (buttons & menu items call same logic)
        ActionListener loadAction = e -> loadData();
        ActionListener saveAction = e -> saveDataToFile();
        ActionListener clearAction = e -> clearData();

        btnLoad.addActionListener(loadAction);
        miLoad.addActionListener(loadAction);

        btnSave.addActionListener(saveAction);
        miSave.addActionListener(saveAction);

        btnClear.addActionListener(clearAction);
        miClear.addActionListener(clearAction);

        miExit.addActionListener(e -> System.exit(0));
    }

    private void loadData() {
        // Use sampleData (this simulates "loading from memory")
        int[][] data = sampleData;
        int total = calc.TotalSales(data);
        double avg = calc.AverageSales(data);
        int max = calc.MaxSale(data);
        int min = calc.MinSale(data);
        int limit = (Integer) spLimit.getValue();
        int over = calc.countOverLimit(data, limit);
        int under = calc.countUnderOrEqualLimit(data, limit);
        int years = data.length;

        lblYearsProcessed.setText("Years processed: " + years);

        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT SALES REPORT - 2025\n");
        sb.append("--------------------------------\n");
        sb.append(String.format("Total sales: %d%n", total));
        sb.append(String.format("Average sales: %d%n", Math.round(avg)));
        sb.append(String.format("Maximum sale: %d%n", max));
        sb.append(String.format("Minimum sale: %d%n", min));
        sb.append("\n");
        sb.append(String.format("Sales limit: %d%n", limit));
        sb.append(String.format("Sales over limit: %d%n", over));
        sb.append(String.format("Sales under or equal to limit: %d%n", under));
        sb.append("\n");
        sb.append("Data detail (years x quarters):\n");
        for (int i = 0; i < data.length; i++) {
            sb.append("Year ").append(i+1).append(": ");
            for (int v : data[i]) sb.append(v).append(" ");
            sb.append("\n");
        }

        txtReport.setText(sb.toString());
    }

    private void saveDataToFile() {
        String content = txtReport.getText();
        if (content == null || content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No report to save. Please Load Product Data first.", "No data", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Use JFileChooser to let user pick location, default file name data.txt
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("data.txt"));
        int choice = chooser.showSaveDialog(this);
        if (choice != JFileChooser.APPROVE_OPTION) return;

        File f = chooser.getSelectedFile();
        try (FileWriter fw = new FileWriter(f)) {
            fw.write("DATA LOG\n");
            fw.write("*******************************\n\n");
            fw.write(content);
            fw.flush();
            JOptionPane.showMessageDialog(this, "Saved to " + f.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearData() {
        txtReport.setText("");
        lblYearsProcessed.setText("Years processed: 0");
    }

    public static void main(String[] args) {
        // ensure GUI on EDT
        SwingUtilities.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}
