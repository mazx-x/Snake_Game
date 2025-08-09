import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TabbedWindow extends JFrame{
    private JPanel mainPanel;
    private JTabbedPane tabs;
    private JComboBox comboBox;
    private JLabel useLoginPageLabel;
    private JComboBox comboBox1;


    TabbedWindow() {
        init();
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TabbedWindow().setVisible(true);
            }
        });
    }


    private void init(){
        setContentPane(mainPanel);
        setMinimumSize(new Dimension(450,350));
        setTitle("GUI-Experimental");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        String[] userLoginPageItems = {"Sign In","Sign Up"};
        comboBox = new JComboBox(userLoginPageItems);
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBox.getSelectedItem() == "Sign In"){
                    new LoginForm();
                    dispose();
                } else if (comboBox.getSelectedItem() == "Sign Up") {
                    new registerForm();
                    dispose();
                }
            }
        });
    }

}
