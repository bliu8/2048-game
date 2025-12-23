package org.cis1200.twentyfourtyeight;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ExpectimaxAlgorithm {
    private final TwentyFortyEight tfe = new TwentyFortyEight();

    public String findMove(int[][] board) {
        final int depth = 5;
        double maxValue = Double.NEGATIVE_INFINITY;
        String bestMove = "";
        String[] possibleMoves = {"l", "r", "u", "d"};

        for (String move : possibleMoves) {
            int[][] resultingBoard;
            int scoreInc;

            resultingBoard = tfe.simMove(board, move).nextBoard();
            scoreInc = tfe.simMove(board, move).scoreInc();

            if (Arrays.deepEquals(resultingBoard, board)) {
                continue;
            }

            double expectedValue = expectation(resultingBoard, depth - 1);

            double totalValue = scoreInc + expectedValue;

            if (totalValue > maxValue) {
                maxValue = totalValue;
                bestMove = move;
            }
        }
        return bestMove;
    }

    public double getMaxValue(int[][] board, int depth) {
        if (depth == 0 || !tfe.possibleMove(board)) {
            return heuristic(board);
        }

        double maxValue = Double.NEGATIVE_INFINITY;
        String[] possibleMoves = {"l", "r", "u", "d"};

        for (String move : possibleMoves) {
            int[][] resultingBoard;
            int scoreInc;

            resultingBoard = tfe.simMove(board, move).nextBoard();
            scoreInc = tfe.simMove(board, move).scoreInc();

            if (Arrays.deepEquals(resultingBoard, board)) {
                continue;
            }

            double expectedValue = expectation(resultingBoard, depth - 1);

            double totalValue = scoreInc + expectedValue;

            maxValue = Math.max(maxValue, totalValue);
        }

        return maxValue;

    }

    public double expectation(int[][] board, int depth) {
        if (depth == 0) {
            return heuristic(board);
        }

        ArrayList<int[]> emptyTiles = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    emptyTiles.add(new int[]{i, j});
                }
            }
        }

        double expectedValue = 0;

        for (int[] tile : emptyTiles) {
            int[][] boardWith2 = tfe.copyBoard(board);
            boardWith2[tile[0]][tile[1]] = 2;
            expectedValue += (0.9 / emptyTiles.size()) * getMaxValue(boardWith2, depth - 1);

            int[][] boardWith4 = tfe.copyBoard(board);
            boardWith4[tile[0]][tile[1]] = 4;
            expectedValue += (0.1 / emptyTiles.size()) * getMaxValue(boardWith4, depth - 1);
        }

        return expectedValue;
    }

    public double heuristic(int[][] board) {
        final double EMPTY_WEIGHT = 1.0;
        final double SMOOTHNESS_WEIGHT = 1.0;
        final double BORDER_WEIGHT = 1.0;

        return EMPTY_WEIGHT * calculateEmptiness(board)
                + SMOOTHNESS_WEIGHT * calculateSmoothness(board)
                + BORDER_WEIGHT * calculateBorder(board);

    }

    public double calculateEmptiness(int[][] board) {
        double emptyCount = 0.0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    emptyCount += 1.0;
                }
            }
        }
        return emptyCount;
    }

    public double calculateSmoothness(int[][] board) {
        double res = 0.0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i - 1 != -1) {
                    res -= Math.abs(board[i][j] - board[i - 1][j]);
                }
                if (j - 1 != -1) {
                    res -= Math.abs(board[i][j] - board[i][j - 1]);
                }
                if (i + 1 != 4) {
                    res -= Math.abs(board[i][j] - board[i + 1][j]);
                }
                if (j + 1 != 4) {
                    res -= Math.abs(board[i][j] - board[i][j + 1]);
                }
            }
        }
        return res;
    }

    public double calculateBorder(int[][] board) {
        double res = 0.0;
        ArrayList<Integer> values = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                res -= board[i][j] * Math.min(Math.min(3 - i, i), Math.min(3 - j, j));
                values.add(board[i][j]);
            }
        }
        int maxValue = Collections.max(values);
        if (board[0][0] == maxValue || board[3][0] == maxValue ||
                board[0][3] == maxValue || board[3][3] == maxValue) {
            res += maxValue * 2;
        }
        return res;
    }
}
