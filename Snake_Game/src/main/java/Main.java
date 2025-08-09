import javax.swing.*;

public class Main extends JFrame {

    private Main(){
        int boardWidth = 600;
        int boardHeight = 600;


        setVisible(true);
        setSize(boardWidth,boardHeight);
        setTitle("Snake Game");
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel(boardWidth,boardHeight);
        add(gamePanel);
        pack();
        gamePanel.requestFocus();
    }

    public static void main(String[] args) {
        new Main();
    }
}
