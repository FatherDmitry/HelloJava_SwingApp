import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("First_JApp");
        JLabel label = new JLabel("Hello Java!", JLabel.CENTER); // Расположение надписи в центре окна приложения

        frame.add(label);
        frame.setSize(350, 350); // Размер окна приложения
        frame.setVisible(true);
    }
}