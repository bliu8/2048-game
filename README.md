# 2048 Game

A Java implementation of the classic 2048 puzzle game with AI-powered move suggestions using the Expectimax algorithm.

## Overview

This is a complete implementation of the 2048 game built with Java Swing. The game features:
- Classic 2048 gameplay with arrow key controls
- Undo functionality to revert moves
- Save/Load game state to/from file
- AI move suggestions using the Expectimax algorithm (press spacebar)

## How to Play

- Use arrow keys (↑ ↓ ← →) to move tiles in that direction
- Tiles with the same value merge when they collide
- The goal is to create a tile with value 2048
- Press **Spacebar** to see the AI's suggested optimal move
- Use **Undo** to revert your last move
- Use **Save** to save your current game state
- Use **Load** to restore a previously saved game

## Project Structure

- `Run2048.java` - Main entry point, sets up the GUI window
- `GameBoard.java` - Handles the visual display and user input
- `TwentyFortyEight.java` - Core game logic and state management
- `ExpectimaxAlgorithm.java` - AI algorithm for optimal move suggestions

## Expectimax Algorithm

The game includes an AI-powered move suggestion system based on the **Expectimax algorithm**, a variant of the minimax algorithm designed for games with probabilistic elements. Unlike minimax, which assumes that there is an adverserial opponent, Expectimax accounts for the random nature of tile placement in 2048.

### How It Works

The algorithm uses a **two-player game tree** where:
- **Max nodes** (player's turn): The algorithm evaluates all four possible moves (left, right, up, down) and selects the one that maximizes the expected future value.
- **Chance nodes** (game's turn): After each player move, the game randomly places a new tile (2 or 4) in an empty cell. The algorithm calculates the expected value by considering all possible tile placements weighted by their probabilities.

### Search Strategy

The implementation uses a **depth-limited search** with a default depth of 5 moves ahead. At each level:
1. The algorithm simulates all possible player moves
2. For each move, it considers all possible tile placements (2 with 90% probability, 4 with 10% probability)
3. It recursively evaluates future game states until reaching the depth limit
4. Returns the move that maximizes the expected heuristic value

### Heuristic Function

The algorithm evaluates board positions using a weighted combination of three factors:

1. **Emptiness**: Rewards boards with more empty tiles, as they provide more flexibility for future moves
2. **Smoothness**: Penalizes large differences between adjacent tiles, encouraging tiles of similar values to be grouped together
3. **Border Placement**: Encourages large tiles to be positioned at the corners and edges of the board, with a bonus for having the maximum tile in a corner position

## Core Concepts

1. **2D Arrays** - Tracks the 4x4 game board state
2. **Collections** - ArrayLists for storing game history (undo functionality)
3. **File I/O** - Save/load game state to/from text files
4. **Expectimax Algorithm** - AI that looks multiple moves ahead to suggest optimal moves
