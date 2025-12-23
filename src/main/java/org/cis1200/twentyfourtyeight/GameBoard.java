package org.cis1200.twentyfourtyeight;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
// import java.awt.event.MouseAdapter;
// import java.awt.event.MouseEvent;

/**
 * This class instantiates a TwentyFortyEight object, which is the model for the game.
 * As the user presses keys, the model is updated. Whenever the model
 * is updated, the game board repaints itself and updates its status JLabel to
 * reflect the current state of the model.
 * 
 * This game adheres to a Model-View-Controller design framework. This
 * framework is very effective for turn-based games. We STRONGLY
 * recommend you review these lecture slides, starting at slide 8,
 * for more details on Model-View-Controller:
 * https://www.seas.upenn.edu/~cis120/current/files/slides/lec37.pdf
 * 
 * In a Model-View-Controller framework, GameBoard stores the model as a field
 * and acts as both the controller (with a KeyListener) and the view (with
 * its paintComponent method and the status JLabel).
 */
@SuppressWarnings("serial")
public class GameBoard extends JPanel {

    private TwentyFortyEight tfe; // model for the game
    private JLabel status; // current status text

    // Game constants
    public static final int BOARD_WIDTH = 600;
    public static final int BOARD_HEIGHT = 600;

    private ExpectimaxAlgorithm alg = new ExpectimaxAlgorithm();

    /**
     * Initializes the game board.
     */
    public GameBoard(JLabel statusInit) {
        // creates border around the court area, JComponent method
        setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // Enable keyboard focus on the court area. When this component has the
        // keyboard focus, key events are handled by its key listener.
        setFocusable(true);

        tfe = new TwentyFortyEight(); // initializes model for the game
        status = statusInit; // initializes the status JLabel

        /*
         * Listens for key presses. Updates the model, then updates the game
         * board based off of the updated model.
         */
        addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (!tfe.isGameOver()) {
                    if (e.getKeyCode() == KeyEvent.VK_UP) {
                        tfe.playTurn("u");
                    } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        tfe.playTurn("d");
                    } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        tfe.playTurn("l");
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        tfe.playTurn("r");
                    } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                        tfe.playTurn(alg.findMove(tfe.getBoard()));
                    }

                    updateStatus(); // updates the status JLabel
                    repaint(); // repaints the game board
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });
    }

    /**
     * (Re-)sets the game to its initial state.
     */
    public void reset() {
        tfe.reset();
        updateStatus();
        repaint();

        // Makes sure this component has keyboard/mouse focus
        requestFocusInWindow();
    }

    /**
     * Undos the previous move.
     */
    public void undo() {
        tfe.undo();
        updateStatus();
        repaint();

        // Makes sure this component has keyboard/mouse focus
        requestFocusInWindow();
    }

    /**
     * Saves the current game state in a file.
     */
    public void save() {
        if (!tfe.isGameOver()) {
            tfe.save();
            updateStatus();
        } else {
            status.setText("Cannot save a completed game!");
        }

        repaint();

        // Makes sure this component has keyboard/mouse focus
        requestFocusInWindow();
    }

    /**
     * Loads the current game state in a file.
     */
    public void load() {
        tfe.load();
        updateStatus();
        repaint();

        // Makes sure this component has keyboard/mouse focus
        requestFocusInWindow();
    }

    private void errorStatus(String message) {
        status.setText("Error! " + message);
        repaint();

        // Makes sure this component has keyboard/mouse focus
        requestFocusInWindow();
    }

    /**
     * Updates the JLabel to reflect the current state of the game.
     */
    private void updateStatus() {
        if (tfe.hasWon()) {
            status.setText("You won! " + tfe.getScore() + "  |  " + tfe.getTurns());
            return;
        }
        if (tfe.isGameOver()) {
            status.setText("GAME OVER! " + tfe.getScore() + "  |  " + tfe.getTurns());
            return;
        }
        if (!tfe.getErrorMessage().isEmpty()) {
            status.setText(tfe.getErrorMessage());
        } else {
            status.setText(tfe.getScore() + "  |  " + tfe.getTurns());
        }
    }

    /**
     * Draws the game board.
     * 
     * There are many ways to draw a game board. This approach
     * will not be sufficient for most games, because it is not
     * modular. All of the logic for drawing the game board is
     * in this method, and it does not take advantage of helper
     * methods. Consider breaking up your paintComponent logic
     * into multiple methods or classes, like Mushroom of Doom.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draws board grid
        int unitWidth = BOARD_WIDTH / 4;
        int unitHeight = BOARD_HEIGHT / 4;

        g.drawLine(unitWidth, 0, unitWidth, BOARD_HEIGHT);
        g.drawLine(unitWidth * 2, 0, unitWidth * 2, BOARD_HEIGHT);
        g.drawLine(unitWidth * 3, 0, unitWidth * 3, BOARD_HEIGHT);
        g.drawLine(0, unitHeight, BOARD_WIDTH, unitHeight);
        g.drawLine(0, unitHeight * 2, BOARD_WIDTH, unitHeight * 2);
        g.drawLine(0, unitHeight * 3, BOARD_WIDTH, unitHeight * 3);

        // Draws the numbers
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int state = tfe.getCell(j, i);
                if (state != 0) {
                    g.setFont(new Font("Verdana", Font.BOLD, 30));
                    g.drawString(Integer.toString(state), 50 + 150 * j, 80 + 150 * i);
                }
            }
        }
    }

    /**
     * Returns the size of the game board.
     */
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH, BOARD_HEIGHT);
    }
}
