
 import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MiniMinecraft extends JPanel implements KeyListener, MouseListener {

    int rows = 20;
    int cols = 20;
    int tileSize = 30;

    int[][] world = new int[rows][cols];

    int playerX = 5;
    int playerY = 5;

    public MiniMinecraft() {
        JFrame frame = new JFrame("Mini Minecraft 2D");
        frame.setSize(cols * tileSize, rows * tileSize);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.addKeyListener(this);
        addMouseListener(this);
        frame.setVisible(true);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // draw world
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (world[i][j] == 1) {
                    g.setColor(Color.GREEN); // block
                } else {
                    g.setColor(Color.LIGHT_GRAY); // empty
                }
                g.fillRect(j * tileSize, i * tileSize, tileSize, tileSize);

                g.setColor(Color.BLACK);
                g.drawRect(j * tileSize, i * tileSize, tileSize, tileSize);
            }
        }

        // draw player
        g.setColor(Color.RED);
        g.fillOval(playerX * tileSize, playerY * tileSize, tileSize, tileSize);
    }

    // movement
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_W && playerY > 0) playerY--;
        if (key == KeyEvent.VK_S && playerY < rows - 1) playerY++;
        if (key == KeyEvent.VK_A && playerX > 0) playerX--;
        if (key == KeyEvent.VK_D && playerX < cols - 1) playerX++;

        repaint();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    // mouse actions
    public void mousePressed(MouseEvent e) {
        int x = e.getX() / tileSize;
        int y = e.getY() / tileSize;

        if (x >= 0 && x < cols && y >= 0 && y < rows) {
            if (SwingUtilities.isLeftMouseButton(e)) {
                world[y][x] = 0; // break block
            } else if (SwingUtilities.isRightMouseButton(e)) {
                world[y][x] = 1; // place block
            }
        }

        repaint();
    }

    public void mouseClicked(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new MiniMinecraft();
    }
}

