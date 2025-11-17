import java.awt.*;

public class MultiplicationTable extends Frame{
    int n=5;
    public MultiplicationTable(){
        setTitle("Table");
        setSize(300,400);
        setVisible(true);
    }
    public void paint(Graphics g){
        int x = 100,y =100;
        for(int i =1 ; i< 10 ; i++){
            g.drawString(n +" X "+i+" = "+n*i, x, y+=20);
        }
    }
    public static void main(String[] args) {
        new MultiplicationTable();
    }
}