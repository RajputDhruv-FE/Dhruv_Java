import java.awt.*;
import java.awt.event.*;

public class TickTackToe extends Frame implements ActionListener{
    Button n1,n2,n3,n4,n5,n6,n7,n8,n9,accept;
    String[] board = new String[9];
    Label l1;
    boolean xS_Turn=true;
    Dialog d1;
    public TickTackToe(){
        setSize(300,400);
        setTitle("Tick-Tack-Toe");
        l1=new Label("X's Turn");
        l1.setFont(new Font("Arial",Font.BOLD,20));
        l1.setAlignment(Label.CENTER);
        add(l1,BorderLayout.NORTH);
        Panel p1 = new Panel();
        p1.setLayout(new GridLayout(3, 3,10,10));
        n1= new Button();
        n2= new Button();
        n3= new Button();
        n4= new Button();
        n5= new Button();
        n6= new Button();
        n7= new Button();
        n8= new Button();
        n9= new Button();
        n1.setFont(new Font("Arial",Font.BOLD,35));
        n2.setFont(new Font("Arial",Font.BOLD,35));
        n3.setFont(new Font("Arial",Font.BOLD,35));
        n4.setFont(new Font("Arial",Font.BOLD,35));
        n5.setFont(new Font("Arial",Font.BOLD,35));
        n6.setFont(new Font("Arial",Font.BOLD,35));
        n7.setFont(new Font("Arial",Font.BOLD,35));
        n8.setFont(new Font("Arial",Font.BOLD,35));
        n9.setFont(new Font("Arial",Font.BOLD,35));
        p1.add(n1);
        p1.add(n2);
        p1.add(n3);
        p1.add(n4);
        p1.add(n5);
        p1.add(n6);
        p1.add(n7);
        p1.add(n8);
        p1.add(n9);
        add(p1,BorderLayout.CENTER);
        n1.addActionListener(this);
        n2.addActionListener(this);
        n3.addActionListener(this);
        n4.addActionListener(this);
        n5.addActionListener(this);
        n6.addActionListener(this);
        n7.addActionListener(this);
        n8.addActionListener(this);
        n9.addActionListener(this);
        setVisible(true);


    }


    public void actionPerformed(ActionEvent e){

        if(e.getSource() == n1){
            if(xS_Turn){
                xS_Turn= false;
                 n1.setLabel("X");
                 board[0]="X";
                 l1.setText("O's Turn");
                n1.setBackground(Color.CYAN);
            }
            else{
                xS_Turn= true;
                 n1.setLabel("O");
                 board[0]="O";
                 l1.setText("X's Turn");
                n1.setBackground(Color.MAGENTA);

            }
            n1.setEnabled(false);
           
        }
         if(e.getSource() == n2){
            if(xS_Turn){
                xS_Turn= false;
                 n2.setLabel("X");
                 board[1]="X";
                 l1.setText("O's Turn");
                n2.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n2.setLabel("O");
                 board[1]="O";
                 l1.setText("X's Turn");
                n2.setBackground(Color.MAGENTA);
                 
            }
            n2.setEnabled(false);
        }
         if(e.getSource() == n3){
            if(xS_Turn){
                xS_Turn= false;
                 n3.setLabel("X");
                 board[2]="X";
                 l1.setText("O's Turn");
                n3.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n3.setLabel("O");
                 board[2]="O";
                 l1.setText("X's Turn");
                n3.setBackground(Color.MAGENTA);

            }
            n3.setEnabled(false);
        }
         if(e.getSource() == n4){
            if(xS_Turn){
                xS_Turn= false;
                 n4.setLabel("X");
                 board[3]="X";
                 l1.setText("O's Turn");
                n4.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n4.setLabel("O");
                 board[3]="O";
                 l1.setText("X's Turn");
                n4.setBackground(Color.MAGENTA);

            }
            n4.setEnabled(false);
        }
         if(e.getSource() == n5){
            if(xS_Turn){
                xS_Turn= false;
                 n5.setLabel("X");
                 board[4]="X";
                 l1.setText("O's Turn");
                n5.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n5.setLabel("O");
                 board[4]="O";
                 l1.setText("X's Turn");
                n5.setBackground(Color.MAGENTA);

            }
            n5.setEnabled(false);
        }
         if(e.getSource() == n6){
            if(xS_Turn){
                xS_Turn= false;
                 n6.setLabel("X");
                 board[5]="X";
                 l1.setText("O's Turn");
                n6.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n6.setLabel("O");
                 board[5]="O";
                 l1.setText("X's Turn");
                n6.setBackground(Color.MAGENTA);

            }
            n6.setEnabled(false);
        }
         if(e.getSource() == n7){
            if(xS_Turn){
                xS_Turn= false;
                 n7.setLabel("X");
                 board[6]="X";
                 l1.setText("O's Turn");
                n7.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n7.setLabel("O");
                 board[6]="O";
                 l1.setText("X's Turn");
                n7.setBackground(Color.MAGENTA);

            }
            n7.setEnabled(false);
        }
         if(e.getSource() == n8){
            if(xS_Turn){
                xS_Turn= false;
                 n8.setLabel("X");
                 board[7]="X";
                 l1.setText("O's Turn");
                n8.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n8.setLabel("O");
                 board[7]="O";
                 l1.setText("X's Turn");
                n8.setBackground(Color.MAGENTA);

            }
            n8.setEnabled(false);
        }
         if(e.getSource() == n9){
            if(xS_Turn){
                xS_Turn= false;
                 n9.setLabel("X");
                 board[8]="X";
                 l1.setText("O's Turn");
                n9.setBackground(Color.CYAN);

            }
            else{
                xS_Turn= true;
                 n9.setLabel("O");
                 board[8]="O";
                 l1.setText("X's Turn");
                n9.setBackground(Color.MAGENTA);

            }
            n9.setEnabled(false);
        }

        checkWinner();
    }
   public void checkWinner() {
    int[][] winningPositions = {
        {0, 1, 2}, // Row 1
        {3, 4, 5}, // Row 2
        {6, 7, 8}, // Row 3
        {0, 3, 6}, // Column 1
        {1, 4, 7}, // Column 2
        {2, 5, 8}, // Column 3
        {0, 4, 8}, // Diagonal 1
        {2, 4, 6}  // Diagonal 2
    };

    // Check for winner
    for (int[] pos : winningPositions) {
        int a = pos[0];
        int b = pos[1];
        int c = pos[2];

        // Make sure the spots aren't empty
        if (board[a] != null && board[a].equals(board[b]) && board[a].equals(board[c])) {
            //  board[a].equals("X") ? l1.setText("X wins") : l1.setText("O wins"); 
             l1.setText(board[a].equals("X") ? "X wins" : "O wins");
                showDialog(l1.getText());
            return; 

        }
    }

    // Check for draw
    boolean draw = true;
    for (int i = 0; i < board.length; i++) {
        if (board[i] == null) {
            draw = false;
            break;
        }
    }
    if (draw){
        l1.setText("It's a Draw");
        showDialog(l1.getText());
    }

    // No winner yet
    // return 0; // game still in progress
}

public void showDialog(String message) {
    d1 = new Dialog(this, "Game Over", true);
    d1.setLayout(new FlowLayout());
    accept = new Button("Accept");
    accept.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            d1.setVisible(false);
            dispose();
        }
    });
    d1.add(new Label(message));
    d1.add(accept);
    d1.setSize(200,100);
    d1.setVisible(true);
}

    public static void main(String[] args) {
        new TickTackToe();
    }
}