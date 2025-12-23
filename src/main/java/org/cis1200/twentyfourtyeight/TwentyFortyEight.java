package org.cis1200.twentyfourtyeight;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class TwentyFortyEight {

    private int[][] board;
    private ArrayList<GameState> pastGameStates = new ArrayList<>();
    private int numTurns;
    private int score;
    private boolean gameOver;
    private String errorMessage = "";

    public record MoveResult(int[][] nextBoard, int scoreInc) {
    }

    public record GameState(int[][] board, int score) {
    }

    /**
     * Constructor sets up game state.
     */
    public TwentyFortyEight() {
        reset();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public int[][] copyBoard(int[][] board) {
        int[][] res = new int[4][4];
        for (int i = 0; i < 4; i++) {
            System.arraycopy(board[i], 0, res[i], 0, 4);
        }
        return res;
    }

    public boolean possibleMove(int[][] board) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    return true;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (j < 3 && board[i][j] == board[i][j + 1]) {
                    return true;
                }
                if (i < 3 && board[i][j] == board[i + 1][j]) {
                    return true;
                }
            }
        }

        return false;
    }

    public int[][] transposeBoard(int[][] board) {
        int[][] newBoard = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                newBoard[i][j] = board[j][i];
            }
        }
        return newBoard;
    }

    public MoveResult left(int[][] board) {
        int[][] res = new int[4][4];
        int scoreGained = 0;
        for (int i = 0; i < 4; i++) {
            int[] newRow = new int[4];
            int index = 0;
            for (int j = 0; j < 4; j++) {
                if (board[i][j] != 0) {
                    newRow[index] = (board[i][j]);
                    index++;
                }
            }
            for (int j = 0; j < 3; j++) {
                if (newRow[j] == newRow[j + 1] && newRow[j] != 0) {
                    int incScore = newRow[j] + newRow[j + 1];
                    scoreGained += incScore;
                    newRow[j] = incScore;
                    for (int k = j + 1; k < 3; k++) {
                        newRow[k] = newRow[k + 1];
                    }
                    newRow[3] = 0;
                }
            }
            res[i] = newRow;
        }
        return new MoveResult(res, scoreGained);
    }

    public MoveResult right(int[][] board) {
        int[][] res = new int[4][4];
        int scoreGained = 0;
        for (int i = 0; i < 4; i++) {
            int[] newRow = new int[4];
            int index = 3;
            for (int j = 3; j >= 0; j--) {
                if (board[i][j] != 0) {
                    newRow[index] = (board[i][j]);
                    index--;
                }
            }
            for (int j = 3; j > 0; j--) {
                if (newRow[j] == newRow[j - 1] && newRow[j] != 0) {
                    int incScore = newRow[j] + newRow[j - 1];
                    scoreGained += incScore;
                    newRow[j] = incScore;
                    for (int k = j - 1; k > 0; k--) {
                        newRow[k] = newRow[k - 1];
                    }
                    newRow[0] = 0;
                }
            }
            res[i] = newRow;
        }
        return new MoveResult(res, scoreGained);
    }

    public MoveResult up(int[][] board) {
        int[][] res = new int[4][4];
        int scoreGained = 0;
        int[][] boardCopy = transposeBoard(board);
        for (int i = 0; i < 4; i++) {
            int[] newRow = new int[4];
            int index = 0;
            for (int j = 0; j < 4; j++) {
                if (boardCopy[i][j] != 0) {
                    newRow[index] = (boardCopy[i][j]);
                    index++;
                }
            }
            for (int j = 0; j < 3; j++) {
                if (newRow[j] == newRow[j + 1] && newRow[j] != 0) {
                    int incScore = newRow[j] + newRow[j + 1];
                    scoreGained += incScore;
                    newRow[j] = incScore;
                    for (int k = j + 1; k < 3; k++) {
                        newRow[k] = newRow[k + 1];
                    }
                    newRow[3] = 0;
                }
            }
            boardCopy[i] = newRow;
        }
        res = transposeBoard(boardCopy);
        return new MoveResult(res, scoreGained);
    }

    public MoveResult down(int[][] board) {
        int[][] res = new int[4][4];
        int scoreGained = 0;
        int[][] boardCopy = transposeBoard(board);
        for (int i = 0; i < 4; i++) {
            int[] newRow = new int[4];
            int index = 3;
            for (int j = 3; j >= 0; j--) {
                if (boardCopy[i][j] != 0) {
                    newRow[index] = (boardCopy[i][j]);
                    index--;
                }
            }
            for (int j = 3; j > 0; j--) {
                if (newRow[j] == newRow[j - 1] && newRow[j] != 0) {
                    int incScore = newRow[j] + newRow[j - 1];
                    scoreGained += incScore;
                    newRow[j] = incScore;
                    for (int k = j - 1; k > 0; k--) {
                        newRow[k] = newRow[k - 1];
                    }
                    newRow[0] = 0;
                }
            }
            boardCopy[i] = newRow;
        }
        res = transposeBoard(boardCopy);
        return new MoveResult(res, scoreGained);
    }

    public void addRandom() {
        Random random = new Random();
        int val;
        if (random.nextInt(10) == 1) {
            val = 4;
        } else {
            val = 2;
        }
        ArrayList<Integer> emptyRows = new ArrayList<Integer>();
        ArrayList<Integer> emptyCols = new ArrayList<Integer>();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    emptyRows.add(i);
                    emptyCols.add(j);
                }
            }
        }
        int rand = random.nextInt(emptyRows.size());
        board[emptyRows.get(rand)][emptyCols.get(rand)] = val;
    }

    /**
     * playTurn allows players to play a turn. Returns true if the move is
     * successful and false if a player tries to play in a location that is
     * taken or after the game has ended. If the turn is successful and the game
     * has not ended, the player is changed. If the turn is unsuccessful or the
     * game has ended, the player is not changed.
     *
     * @param direction of movement
     */
    public void playTurn(String direction) {
        errorMessage = "";
        if (direction.equals("l")) {
            MoveResult moveResult = left(board);
            int[][] res = moveResult.nextBoard();
            if (Arrays.deepEquals(res, board)) {
                return;
            }
            score += moveResult.scoreInc();
            board = res;
            pastGameStates.add(new GameState(copyBoard(board), score));
        } else if (direction.equals("r")) {
            MoveResult moveResult = right(board);
            int[][] res = moveResult.nextBoard();
            if (Arrays.deepEquals(res, board)) {
                return;
            }
            score += moveResult.scoreInc();
            board = res;
            pastGameStates.add(new GameState(copyBoard(board), score));
        } else if (direction.equals("u")) {
            MoveResult moveResult = up(board);
            int[][] res = moveResult.nextBoard();
            if (Arrays.deepEquals(res, board)) {
                return;
            }
            score += moveResult.scoreInc();
            board = res;
            pastGameStates.add(new GameState(copyBoard(board), score));
        } else if (direction.equals("d")) {
            MoveResult moveResult = down(board);
            int[][] res = moveResult.nextBoard();
            if (Arrays.deepEquals(res, board)) {
                return;
            }
            score += moveResult.scoreInc();
            board = res;
            pastGameStates.add(new GameState(copyBoard(board), score));
        } else {
            return;
        }

        numTurns++;
        addRandom();
        if (!possibleMove(board)) {
            gameOver = true;
        }
    }

    public MoveResult simMove(int[][] board, String direction) {
        if (direction.equals("l")) {
            return left(board);
        }
        if (direction.equals("r")) {
            return right(board);
        }
        if (direction.equals("u")) {
            return up(board);
        }
        if (direction.equals("d")) {
            return down(board);
        }
        return null;
    }

    public int[][] getBoard() {
        return board;
    }

    public void setBoard(int[][] newBoard) {
        board = newBoard;
    }

    public String getScore() {
        return "Score: " + String.valueOf(score);
    }

    public int score() {
        return score;
    }

    public String getTurns() {
        return "Turns: " + String.valueOf(numTurns);
    }

    public int turns() {
        return numTurns;
    }

    /**
     * getGameState gets the current game state and returns it as a String.
     */
    public String getStringOfGameState() {
        StringBuilder res = new StringBuilder();
        res.append(numTurns).append("\n");
        res.append(score).append("\n");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                res.append(board[i][j]);
                if (j < 3) {
                    res.append(" | ");
                }
            }
            if (i < 3) {
                res.append("\n--------------\n");
            }
        }
        return res.toString();
    }

    /**
     * getGameState gets the current game state and returns it as a String.
     */
    public int[][] getGameStateFromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Text is null or empty.");
        }

        String[] lines = text.split("\n");
        if (lines.length < 9) {
            throw new IllegalArgumentException("Not enough lines.");
        }

        int row = 0;
        int[][] newBoard = new int[4][4];

        try {
            numTurns = Integer.parseInt(String.valueOf(lines[0]));
            score = Integer.parseInt(String.valueOf(lines[1]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Turns or score has an invalid number format.");
        }

        for (String line : lines) {
            if (!line.contains("|")) {
                continue;
            }

            int col = 0;
            StringBuilder numString = new StringBuilder();

            if (row >= 4) {
                throw new IllegalArgumentException("Too many rows!");
            }

            for (int i = 0; i < line.length(); i++) {
                if (col >= 4) {
                    throw new IllegalArgumentException("Too many columns!");
                }
                char c = line.charAt(i);
                if (c == '|' || c == ' ') {
                    if (!numString.isEmpty()) {
                        try {
                            newBoard[row][col] = Integer.parseInt(numString.toString());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Invalid number format.");
                        }
                        numString.setLength(0);
                        col++;
                    }
                } else {
                    numString.append(c);
                }
            }

            if (!numString.isEmpty()) {
                try {
                    newBoard[row][col] = Integer.parseInt(numString.toString());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format.");
                }
            }

            row++;
        }

        return newBoard;
    }

    /**
     * printGameState prints the current game state
     * for debugging.
     */
    public void printGameState() {
        System.out.println("\n\nTurn " + numTurns + ":\n");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < 3) {
                    System.out.print(" | ");
                }
            }
            if (i < 3) {
                System.out.println("\n--------------\n");
            }
        }
    }

    /**
     * reset (re-)sets the game state to start a new game.
     */
    public void reset() {
        board = new int[4][4];
        addRandom();
        addRandom();
        numTurns = 0;
        gameOver = false;
        score = 0;

        pastGameStates.clear();

        pastGameStates.add(new GameState(copyBoard(board), score));
    }

    /**
     * undoes the previous move in the game.
     */
    public void undo() {
        if (pastGameStates.isEmpty()) {
            errorMessage = "Can't undo if you haven't made any moves!";
            return;
        }

        GameState prevState = pastGameStates.get(pastGameStates.size() - 1);
        board = prevState.board();
        score = prevState.score();

        pastGameStates.remove(pastGameStates.size() - 1);

        numTurns -= 1;
    }

    /**
     * saves the current game state into a txt file.
     */
    public void save() {
        if (gameOver) {
            errorMessage = "Can't save a game that's completed!";
            return;
        }
        String saveText = getStringOfGameState();
        String savePath = "game.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(savePath))) {
            writer.write(saveText);
        } catch (IOException e) {
            System.out.println("Error writing to the file " + savePath + ": " + e.getMessage());
            errorMessage = "Error writing to the file!";
        }
    }

    /**
     * loads the current game state from a txt file.
     */
    public void load() {

        StringBuilder text = new StringBuilder();
        String stringPath = "game.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(stringPath))) {
            String s = br.readLine();
            while (s != null) {
                text.append(s).append("\n");
                s = br.readLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("No file called " + stringPath + ": " + e.getMessage());
            errorMessage = "File game.txt does not exist.";
            return;
        } catch (IOException e) {
            System.out.println("Error reading from the file " + stringPath + ": " + e.getMessage());
            errorMessage = "Error reading from the file!";
            return;
        }

        if (text.toString().isEmpty()) {
            errorMessage = "File is empty.";
            System.out.println(errorMessage);
            return;
        }

        try {
            board = getGameStateFromString(text.toString());
            pastGameStates.clear();
            errorMessage = "";
            gameOver = !possibleMove(board);
        } catch (Exception e) {
            System.out.println("Error getting game state from file: " + e.getMessage());
            errorMessage = "There was an error trying to load from the file.";
        }
    }

    public boolean hasWon() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] >= 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * getCell is a getter for the contents of the cell specified by the method
     * arguments.
     *
     * @param c column to retrieve
     * @param r row to retrieve
     * @return an integer denoting the contents of the corresponding cell on the
     *         game board. 0 = empty, otherwise it is the tile value (2, 4, 8, 16, 32, etc.)
     */
    public int getCell(int c, int r) {
        return board[r][c];
    }

    /**
     * This main method illustrates how the model is completely independent of
     * the view and controller. We can play the game from start to finish
     * without ever creating a Java Swing object.
     *
     * This is modularity in action, and modularity is the bedrock of the
     * Model-View-Controller design framework.
     *
     * Run this file to see the output of this method in your console.
     */
    public static void main(String[] args) {
        TwentyFortyEight t = new TwentyFortyEight();

        t.printGameState();

        t.playTurn("u");
        t.printGameState();

        t.playTurn("d");
        t.printGameState();

        t.playTurn("l");
        t.printGameState();

        t.playTurn("r");
        t.printGameState();

        t.playTurn("u");
        t.printGameState();

        t.playTurn("r");
        t.printGameState();

        t.playTurn("l");
        t.printGameState();

        t.playTurn("d");
        t.printGameState();

        t.playTurn("u");
        t.printGameState();
    }
}
