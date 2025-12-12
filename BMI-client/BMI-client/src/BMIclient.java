import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class BMIclient extends JFrame {

    private JTextField weightField, heightField, resultField;
    private JComboBox<String> unitSystemComboBox;
    private JButton calculateButton;

    public BMIclient() {
        setTitle("BMI Calculator Client");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 20, 20));

        Color c = new Color(230, 230, 250);
        getContentPane().setBackground(c);

        JLabel weightLabel = new JLabel("Enter Weight (kg or lbs):");
        weightField = new JTextField();

        JLabel heightLabel = new JLabel("Enter Height (m or inches):");
        heightField = new JTextField();

        JLabel unitSystemLabel = new JLabel("Select Unit System:");
        unitSystemComboBox = new JComboBox<>(new String[]{"Metric (kg/m²)", "Imperial (lbs/in²)"});

        JLabel resultLabel = new JLabel("BMI Result:");
        resultField = new JTextField();
        resultField.setEditable(false);

        calculateButton = new JButton("Calculate BMI");
        calculateButton.addActionListener(this::calculateBMI);

        add(weightLabel);
        add(weightField);
        add(heightLabel);
        add(heightField);
        add(unitSystemLabel);
        add(unitSystemComboBox);
        add(resultLabel);
        add(resultField);
        add(new JLabel()); // Empty cell for spacing
        add(calculateButton);
    }

    private void calculateBMI(ActionEvent e) {
        try {
            double weight = Double.parseDouble(weightField.getText());
            double height = Double.parseDouble(heightField.getText());
            String unitSystem = (String) unitSystemComboBox.getSelectedItem();

            // Convert unit system to "metric" or "imperial"
            String unit = unitSystem.contains("Metric") ? "metric" : "imperial";

            // Construct the URL for the BMI calculation API
            String urlStr = String.format("http://localhost:8080/bmi/calculate?weight=%s&height=%s&unitSystem=%s", weight, height, unit);

            // Send GET request and retrieve the result
            String response = sendGet(urlStr);
            resultField.setText(response.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for weight and height.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String sendGet(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();
        conn.disconnect();
        return response.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BMIclient().setVisible(true));
    }
}
