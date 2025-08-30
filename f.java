import javax.swing.*;

public class f {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First App");
        JButton button = new JButton("Click Me!");

        button.addActionListener(e -> JOptionPane.showMessageDialog(null, "Hello!"));

        frame.add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
