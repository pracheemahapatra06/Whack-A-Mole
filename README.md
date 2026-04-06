# Whack-a-Mole Game

A classic Whack-a-Mole game implemented in Java using Swing GUI framework. Test your reflexes by whacking moles while avoiding bombs and collecting bonus points!

## Features

- **Interactive Gameplay**: Click on moles, bombs, and bonus moles as they appear in the grid
- **Scoring System**:
  - Mole: +100 points
  - Bomb: -500 points (avoid these!)
  - Golden Mole: +1000 points (rare bonus!)
- **Time Challenge**: 30-second rounds to achieve the highest score possible
- **High Score Tracking**: Save and view top 10 high scores
- **Visual Feedback**: Colorful GUI with score and timer display

## How to Play

1. Click "START GAME" to begin a new round
2. Moles, bombs, and golden moles will randomly appear in the holes
3. Click on them as quickly as possible:
   - Hit moles for points
   - Avoid bombs to prevent score penalties
   - Catch golden moles for big bonuses
4. The game lasts 30 seconds - try to get the highest score!
5. Enter your name when the game ends to save your score

## Requirements

- Java 8 or higher
- Swing GUI components (included in standard Java distribution)

## Installation & Running

1. Clone or download the project files
2. Ensure all Java source files are in the `src/` directory
3. Compile the Java files:
   ```bash
   javac src/*.java
   ```
4. Run the game:
   ```bash
   java -cp src WhackAMoleGame
   ```

## File Structure

- `WhackAMoleGame.java` - Main game window and GUI
- `GameEngine.java` - Game logic and timing
- `HoleOccupant.java` - Abstract base class for grid occupants
- `Mole.java` - Standard mole (+100 points)
- `Bomb.java` - Bomb (-500 points)
- `BonusMole.java` - Golden mole (+1000 points)
- `EmptyHole.java` - Empty hole state
- `HighScoreManager.java` - High score persistence
- `PlayerScore.java` - Score data structure
- `HighScoreException.java` - Custom exception for score operations
- `InvalidGameStateException.java` - Custom exception for game state errors

## Images

The game attempts to load the following image files (optional):
- `mole.png` - Image for regular moles
- `bomb.png` - Image for bombs
- `gmole.png` - Image for golden bonus moles

If images are not found, the game will generate colored circle placeholders with text labels.

## High Scores

High scores are automatically saved to `scores.dat` in the working directory. The top 10 scores are maintained and displayed in the high scores dialog.

## Controls

- **Mouse**: Click on holes to whack occupants
- **START GAME**: Begin a new game
- **RESTART**: Restart during an active game
- **High Scores**: View saved high scores

## Game Mechanics

- Game duration: 30 seconds
- Occupant spawn rate: Every 1 second
- Occupant visibility: 2 seconds
- Spawn probabilities:
  - Mole: 70%
  - Bomb: 20%
  - Golden Mole: 10%

## Troubleshooting

- **Images not loading**: The game will use generated placeholders
- **High scores not saving**: Check write permissions in the working directory
- **GUI issues**: Ensure Java Swing is properly installed and configured

## License

This project is open source. Feel free to modify and distribute.
