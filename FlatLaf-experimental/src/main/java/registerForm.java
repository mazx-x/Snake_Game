import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class registerForm extends JFrame{
    private JPanel mainPanel;
    private JTextField nameTextField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton signupButton;
    private JLabel signupLabel;
    private JLabel nameLabel;
    private JLabel passwordLabel;
    private JLabel confirmPasswordLabel;


    public registerForm() {
        init();

        addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {

            }

            @Override
            public void windowClosing(WindowEvent e) {
                new TabbedWindow().setVisible(true);
                dispose();
            }

            @Override
            public void windowClosed(WindowEvent e) {

            }

            @Override
            public void windowIconified(WindowEvent e) {

            }

            @Override
            public void windowDeiconified(WindowEvent e) {

            }

            @Override
            public void windowActivated(WindowEvent e) {

            }

            @Override
            public void windowDeactivated(WindowEvent e) {

            }
        });

        nameTextField.setCaretColor(Color.white);
        passwordField.setCaretColor(Color.white);
        confirmPasswordField.setCaretColor(Color.white);

    }

    private void init(){
        setContentPane(mainPanel);
        setMinimumSize(new Dimension(450,350));
        setTitle("Register GUI-Experimental");
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

}
