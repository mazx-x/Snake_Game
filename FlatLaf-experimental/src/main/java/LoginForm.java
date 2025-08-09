import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JPanel mainPanel;
    private JTextField nameTextField;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel createAnAccountLabel;

    private final String whiteHexCode= "#C3C3C3";


    public LoginForm() {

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


        //Add login button Functionality
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = nameTextField.getText();

                char[] loginPassword = passwordField.getPassword();

                if (username.isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel, "Username Can't Be Empty",
                            "ERROR", JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (loginPassword.length == 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Password Field Can't Be Empty",
                            "ERROR", JOptionPane.ERROR_MESSAGE);
                    return;
                } else {
                    JOptionPane.showMessageDialog(mainPanel, "Login Successful!", " ", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });

        init();

    }


    private void init(){
        setContentPane(mainPanel);
        setMinimumSize(new Dimension(450,350));
        setResizable(false);
        setTitle("Login GUI-Experimental");
        setLocationRelativeTo(null);
        setVisible(true);
    }


}














