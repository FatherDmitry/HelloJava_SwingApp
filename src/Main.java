import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("First_JApp");

        frame.add(new HelloComponent("Hello Java!"));
        frame.setSize(350, 350); // Размер окна приложения
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class HelloComponent extends JComponent implements MouseMotionListener{
    String theMessage;
    int messageX = 125, messageY = 100; // Координаты сообщения

    public HelloComponent(String message){
        theMessage = message;
        addMouseMotionListener(this);
    }

    public void paintComponent(Graphics g){
        g.drawString(theMessage, messageX, messageY);
    }

    public void mouseDragged(MouseEvent e){
        // Сохранение координат курсора и перенести текст сообщения
        messageX = e.getX();
        messageY = e.getY();
        repaint();
    }
    public void mouseMoved(MouseEvent e){ }
}