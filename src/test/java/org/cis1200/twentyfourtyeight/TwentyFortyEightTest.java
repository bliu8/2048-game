package org.cis1200.twentyfourtyeight;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TwentyFortyEightTest {
    TwentyFortyEight t;

    @BeforeEach
    public void setUp() {
        t = new TwentyFortyEight();
    }

    @Test
    public void checkResetConditions() {
        t.reset();

        int countNonzero = 0;
        int countZero = 0;

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (t.getBoard()[row][col] == 0) {
                    countZero++;
                } else if (t.getBoard()[row][col] == 2 || t.getBoard()[row][col] == 4) {
                    countNonzero++;
                }
            }
        }

        assertEquals(0, t.score());
        assertEquals(0, t.turns());
        assertEquals(14, countZero);
        assertEquals(2, countNonzero);
        assertFalse(t.isGameOver());
    }

    @Test
    public void testMergeLeft() {
        int[][] board = {
                {0, 0, 0, 0},
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        TwentyFortyEight.MoveResult result = t.simMove(board, "l");
        int[][] resultBoard = result.nextBoard();
        int scoreInc = result.scoreInc();

        assertEquals(4, resultBoard[1][0]);
        assertEquals(0, resultBoard[1][1]);
        assertEquals(4, scoreInc);
    }

    @Test
    public void testUndo() {
        int[][] board = {
                {0, 0, 0, 0},
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        t.setBoard(board);

        t.playTurn("r");

        assertEquals(4, t.getBoard()[1][3]);
        assertEquals(0, t.getBoard()[1][0]);
        assertEquals(0, t.getBoard()[1][1]);
        assertEquals(4, t.score());
        assertEquals(1, t.turns());

        t.undo();

        assertEquals(0, t.score());
        assertEquals(2, t.getBoard()[1][0]);
        assertEquals(2, t.getBoard()[1][1]);
        assertEquals(0, t.turns());
    }

}
