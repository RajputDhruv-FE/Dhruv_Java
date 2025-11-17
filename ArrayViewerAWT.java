import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ArrayViewerAWT extends Frame implements ActionListener {
    int[] numbers = new int[100];
    TextField indexField, valueField;
    Button showButton;
    Label[] numberLabels = new Label[100];

    public ArrayViewerAWT() {
        // Generate random numbers
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            numbers[i] = rand.nextInt(1000); // random numbers 0–999
        }

        // Set layout of the frame
        setLayout(new BorderLayout());

        // ===== Panel 1 (North) =====
        Panel topPanel = new Panel();
        topPanel.setLayout(new FlowLayout());

        topPanel.add(new Label("Enter Index (0-99): "));
        indexField = new TextField(5);
        topPanel.add(indexField);

        topPanel.add(new Label("Value: "));
        valueField = new TextField(10);
        valueField.setEditable(false);
        topPanel.add(valueField);

        showButton = new Button("Show");
        showButton.addActionListener(this);
        topPanel.add(showButton);

        add(topPanel, BorderLayout.NORTH);

        // ===== Panel 2 (Center) =====
        Panel gridPanel = new Panel();
        gridPanel.setLayout(new GridLayout(10, 10, 2, 2)); // 10x10 grid

        for (int i = 0; i < 100; i++) {
            numberLabels[i] = new Label(String.valueOf(numbers[i]), Label.CENTER);
            numberLabels[i].setBackground(Color.LIGHT_GRAY);
            numberLabels[i].setForeground(Color.BLACK);
            gridPanel.add(numberLabels[i]);
        }

        add(gridPanel, BorderLayout.CENTER);

        // Frame settings
        setTitle("Array Viewer");
        setSize(600, 400);
        setVisible(true);

        // Close window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int index = Integer.parseInt(indexField.getText());

            // Attempt to access array directly (will throw exception if out-of-bounds)
            int value = numbers[index];

            // If no exception, display the value
            valueField.setText(String.valueOf(value));
        } catch (ArrayIndexOutOfBoundsException ex) {
            // This catches index < 0 or index >= 100
            valueField.setText("Out of Bound");
        } catch (NumberFormatException ex) {
            // If input is not an integer
            valueField.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new ArrayViewerAWT();
    }
}
