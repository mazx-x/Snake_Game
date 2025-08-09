import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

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
    private JLabel linkToLoginPage;


    public registerForm(){
        init();

        nameTextField.setCaretColor(Color.white);
        passwordField.setCaretColor(Color.white);
        confirmPasswordField.setCaretColor(Color.white);

        linkToLoginPage.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                new MainGUIForm().setVisible(true);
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
                linkToLoginPage.setForeground(Color.CYAN);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                linkToLoginPage.setForeground(Color.WHITE);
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

    private void init(){
        setContentPane(mainPanel);
        setMinimumSize(new Dimension(450,350));
        setTitle("Register GUI-Experimental");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

}
