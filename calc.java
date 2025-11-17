
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

public class calc extends Frame implements ActionListener {

    TextField tf;
    Button add, sub, mul, div, n0, n1, n2, n3, n4, n5, n6, n7, n8, n9, ce, eq;
    Stack<Integer> s = new Stack<>();

    public calc() {

        setSize(500, 600);
        setTitle("calculator");
        setLayout(new GridLayout(2, 1, 10, 10));
        Panel upper = new Panel();
        Panel lower = new Panel();
        tf = new TextField();
        tf.setEditable(false);
        upper.setLayout(new GridLayout(1, 1));
        upper.add(tf);
        lower.setLayout(new GridLayout(4, 4, 20, 20));

        n0 = new Button("0");
        n0.addActionListener(this);
        lower.add(n0);

        n1 = new Button("1");
        n1.addActionListener(this);
        lower.add(n1);

        n2 = new Button("2");
        n2.addActionListener(this);
        lower.add(n2);

        add = new Button("ADD");
        add.addActionListener(this);
        lower.add(add);

        n3 = new Button("3");
        n3.addActionListener(this);
        lower.add(n3);

        n4 = new Button("4");
        n4.addActionListener(this);
        lower.add(n4);

        n5 = new Button("5");
        n5.addActionListener(this);
        lower.add(n5);

        sub = new Button("SUB");
        sub.addActionListener(this);
        lower.add(sub);

        n6 = new Button("6");
        n6.addActionListener(this);
        lower.add(n6);

        n7 = new Button("7");
        n7.addActionListener(this);
        lower.add(n7);

        n8 = new Button("8");
        n8.addActionListener(this);
        lower.add(n8);

        mul = new Button("MUL");
        sub.addActionListener(this);
        lower.add(mul);

        ce = new Button("CE");
        ce.addActionListener(this);
        lower.add(ce);

        n9 = new Button("9");
        n9.addActionListener(this);
        lower.add(n9);

        eq = new Button("=");
        eq.addActionListener(this);
        lower.add(eq);

        div = new Button("DIV");
        div.addActionListener(this);
        lower.add(div);

        add(upper);
        add(lower);

        setVisible(true);
    }
        @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == n0){
            tf.setText(tf.getText()+"0");
        }
         if(e.getSource() == n1){
            tf.setText(tf.getText()+"1");
        }
         if(e.getSource() == n2){
            tf.setText(tf.getText()+"2");
        }
         if(e.getSource() == n3){
            tf.setText(tf.getText()+"3");
        }
         if(e.getSource() == n4){
            tf.setText(tf.getText()+"4");
        }
         if(e.getSource() == n5){
            tf.setText(tf.getText()+"5");
        }
         if(e.getSource() == n6){
            tf.setText(tf.getText()+"6");
        }
         if(e.getSource() == n7){
            tf.setText(tf.getText()+"7");
        }
         if(e.getSource() == n8){
            tf.setText(tf.getText()+"8");
        }
         if(e.getSource() == n9){
            tf.setText(tf.getText()+"9");
        }
         if(e.getSource() == ce){
            tf.setText("");
        }
         if(e.getSource() == add){
        //    add();
        }

    }

    public static void main(String[] args) {
        new calc();
    }

}
