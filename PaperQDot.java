import java.awt.*;
import java.awt.event.*;
public class PaperQDot extends Frame implements MouseListener{
    int x =0, y =0;
    public PaperQDot(){
        setSize(500,300);
        addMouseListener(this);
        setVisible(true);
    }
    public  void mousePressed(MouseEvent e){}
    public  void mouseReleased(MouseEvent e){}
    public  void mouseEntered(MouseEvent e){}
    public  void mouseExited(MouseEvent e){}
    public void mouseClicked(MouseEvent e){
        x = e.getX();
        y = e.getY();
        System.out.println(x+" "+y);
        repaint();
    }
    public void paint(Graphics g){

        g.fillOval(x,y, 10,10 );
        
    }
    
    public static void main(String[] args) {
        new PaperQDot();
    }

}