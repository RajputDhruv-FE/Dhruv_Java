
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ClientChat extends Frame implements ActionListener, Runnable {

    TextArea textArea;
    TextField textField,nameField;
    Button sendButton,submit;
    Socket socket;
    DataOutputStream dout;
    DataInputStream din;
    Dialog getname;
    String name="";

    public ClientChat() {
        try {
            socket = new Socket("localhost", 6000);
            dout = new DataOutputStream(socket.getOutputStream());
            din = new DataInputStream(socket.getInputStream());
        } catch (Exception e) {
            System.out.println(e);
        }
        setSize(400, 400);
        setLayout(new BorderLayout());
        getname = new Dialog(this, "Enter Name", true);
        getname.setSize(300, 150);
        getname.setLayout(new FlowLayout());
        Label nameLabel = new Label("Enter Name: ");
        nameField = new TextField(20);
        submit = new Button("Submit");

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                name = nameField.getText();
                System.out.println(name);
                setTitle("Chat - " + name);
                getname.dispose();
            }
        });
       
        getname.add(nameLabel);
        getname.add(nameField);
        getname.add(submit);
        getname.setVisible(true);

        textArea = new TextArea();
        textField = new TextField();
        sendButton = new Button("send");
        sendButton.addActionListener(this);
        add(textArea, BorderLayout.CENTER);
        Panel p1 = new Panel();
        p1.setLayout(new GridLayout(1, 2));
        p1.add(textField);
        p1.add(sendButton);
        add(p1, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        setVisible(true);
        Thread t1 = new Thread(this);
        t1.start();

       

    }

    public void actionPerformed(ActionEvent e) {
        try {
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
              if (e.getSource() == sendButton) {
            String msg = textField.getText();
            textArea.append(msg + "\n");
            try {
                out.println(name+": "+msg);
                textField.setText("");

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        } catch (Exception ex) {
        }
       
    }

    public void run() {

        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String msg;
           while((msg = in.readLine()) != null){
                textArea.append( msg + "\n");
           }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
    
    
    public static void main(String[] args) {
        new ClientChat();
    }

}
