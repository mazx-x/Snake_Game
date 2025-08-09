import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainGUIForm extends JFrame {
    private JPanel mainPanel;
    private JTextField nameTextField;
    private JLabel linkToRegisterPage;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel createAnAccountLabel;

    private final String whiteHexCode= "#C3C3C3";


    public MainGUIForm(){

        nameTextField.setCaretColor(Color.white);

        passwordField.setCaretColor(Color.white);


        //Add login button Functionality
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = nameTextField.getText();

                char[] loginPassword = passwordField.getPassword();

                if (username.isEmpty()){
                    JOptionPane.showMessageDialog(mainPanel,"Username Can't Be Empty",
                                                        "ERROR",JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (loginPassword.length == 0) {
                    JOptionPane.showMessageDialog(mainPanel,"Password Field Can't Be Empty",
                                                        "ERROR",JOptionPane.ERROR_MESSAGE);
                    return;
                } else {
                    JOptionPane.showMessageDialog(mainPanel, "Login Successful!", " ", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });


        //
        init();

        linkToRegisterPage.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                new registerForm();
                dispose();

            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                linkToRegisterPage.setForeground(Color.CYAN);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                linkToRegisterPage.setForeground(Color.decode(whiteHexCode));
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                super.mouseWheelMoved(e);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                super.mouseMoved(e);
            }
        });
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainGUIForm().setVisible(true);
            }
        });

    }

    private void init(){
        setContentPane(mainPanel);
        setMinimumSize(new Dimension(450,350));
        setResizable(false);
        setTitle("Login GUI-Experimental");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

}














