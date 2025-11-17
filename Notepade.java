
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Notepade extends Frame implements ActionListener {

    TextArea textArea;
    MenuBar menuBar;
    Menu fileMenu;
    MenuItem newItem, openItem, saveItem, exitItem;

    public Notepade() {
        // Create the main frame
        setTitle("Notepade");
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Create the text area
        textArea = new TextArea();
        add(textArea, BorderLayout.CENTER);

        // Create the menu bar
        menuBar = new MenuBar();
        fileMenu = new Menu("File");

        // Create menu items
        newItem = new MenuItem("New");
        openItem = new MenuItem("Open");
        saveItem = new MenuItem("Save");
        exitItem = new MenuItem("Exit");

        // Add action listeners
        newItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);

        // Add menu items to the file menu
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Add the file menu to the menu bar
        menuBar.add(fileMenu);
        setMenuBar(menuBar);
        // textArea.addKeyListener(this);
        // Add window listener for closing the window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
       

        setVisible(true);
    }


    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == newItem) {
            textArea.setText("");
        } else if (e.getSource() == openItem) {
            // Open file dialog
            FileDialog fileDialog = new FileDialog(this, "Open", FileDialog.LOAD);
            fileDialog.setVisible(true);
            String filePath = fileDialog.getDirectory() + fileDialog.getFile();
            if (fileDialog.getFile() != null) {
                try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                    textArea.setText("");
                    String line;
                    while ((line = br.readLine()) != null) {
                        textArea.append(line + "\n");
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (e.getSource() == saveItem) {
            //open save dialog
            FileDialog fileDialog = new FileDialog(this, "Save", FileDialog.SAVE);
            fileDialog.setVisible(true);
            String filePath = fileDialog.getDirectory() + fileDialog.getFile();
            if (fileDialog.getFile() != null) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
                    bw.write(textArea.getText());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (e.getSource() == exitItem) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Notepade();
    }
}
