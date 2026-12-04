import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
class Mywindow{
    public static void main(String[] args) {
        // Create a new JFrame instance (this is the window)
        JFrame frame = new JFrame("My First Window");
JTextField textField = new JTextField();
textField.setBounds(10, 10, 50, 5); frame.add(textField);
        // Set the default close operation to exit the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the size of the window
        frame.setSize(400, 300);

        // Set the window's visibility to true so that it appears
        frame.setVisible(true);
    }
}
