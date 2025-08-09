import javax.swing.*;

public class Main extends JFrame {

    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = 600;

        JFrame frame = new JFrame();

        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setTitle("Snake Game");
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel(boardWidth,boardHeight);
        frame.requestFocus();
        frame.add(gamePanel);
        frame.pack();
    }
}
