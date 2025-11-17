import java.awt.*;
import java.awt.event.*;
public class AwtKeyEvents extends Frame implements KeyListener{
    int x= 100,y =100;
    public AwtKeyEvents(){
        setSize(500,200);
        setVisible(true);
        addKeyListener(this);
    }
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode() == KeyEvent.VK_UP){
            y-=20;
            repaint();  
        }
        if(e.getKeyCode() == KeyEvent.VK_DOWN){
            y+=20;
            repaint();  
        }
        if(e.getKeyCode() == KeyEvent.VK_LEFT){
            x-=20;
            repaint();  
        }
        if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            x+=20;
            repaint();  
        }
    }
    public  void keyReleased(KeyEvent e){}
    public void keyTyped(KeyEvent e){}

    public void paint(Graphics g){
        g.drawString("Key pressed", x, y);
    }

    public static void main(String[] args) {
        new AwtKeyEvents();
    }


}