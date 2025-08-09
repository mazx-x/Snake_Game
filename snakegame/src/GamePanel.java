import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private class Tile{
        int x;
        int y;

        Tile(int x,int y){
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize;

    Tile snakeHead;

    GamePanel(int boardWidth,int boardHeight){
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;
        setPreferredSize(new Dimension(boardWidth,boardHeight));
        setBackground(Color.BLACK);
        setFocusable(true);

        snakeHead = new Tile(5,5);
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        super.paintComponent(g2d);
        draw(g2d);
    }

    public void draw(Graphics2D g){
        g.setColor(Color.green);
        g.fillRect(snakeHead.x * tileSize,snakeHead.y * tileSize,tileSize,tileSize);
    }
}
