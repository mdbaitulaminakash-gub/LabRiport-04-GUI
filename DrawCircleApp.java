import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class DrawCircleApp  extends JFrame implements ActionListener {

    JButton drawButton, clearButton;
    DrawPanel drawPanel;

    // Constructor
    public DrawCircleApp() {
        setTitle("Draw Circle Application");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Button panel
        drawButton = new JButton("Draw Circle");
        clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(drawButton);
        buttonPanel.add(clearButton);

        // Drawing panel
        drawPanel = new DrawPanel();

        // Add ActionListener
        drawButton.addActionListener(this);
        clearButton.addActionListener(this);

        add(buttonPanel, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Button event handling
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == drawButton) {
            drawPanel.drawCircle();
        } 
        else if (e.getSource() == clearButton) {
            drawPanel.clearPanel();
        }
    }

    // Custom JPanel for drawing
    class DrawPanel extends JPanel {
        int x = -1, y = -1;
        int diameter = 60;

        void drawCircle() {
            Random rand = new Random();
            x = rand.nextInt(getWidth() - diameter);
            y = rand.nextInt(getHeight() - diameter);
            repaint();
        }

        void clearPanel() {
            x = -1;
            y = -1;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (x != -1 && y != -1) {
                g.setColor(Color.RED);
                g.fillOval(x, y, diameter, diameter);
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        new DrawCircleApp();
    }
}