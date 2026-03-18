package com.codedotorg;

import java.util.Random;

public class GameLogic {

    private boolean gameOver;

    public GameLogic() {
        gameOver = false;
    }

    // TAMBAHKAN INI
    public void resetLogic() {
        gameOver = false;
    }

    public String getComputerChoice() {
        String[] options = {"rock", "paper", "scissors"};
        Random random = new Random();
        return options[random.nextInt(3)];
    }

    public String determineWinner(String predictedClass, String computerChoice) {
        if (predictedClass.equalsIgnoreCase(computerChoice)) {
            return getTieResult();
        }

        boolean userWins =
            (predictedClass.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("scissors")) ||
            (predictedClass.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("rock")) ||
            (predictedClass.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("paper"));

        if (userWins) {
            return getUserWinnerResult();
        } else {
            return getComputerWinnerResult();
        }
    }

    public String getTieResult() {
        gameOver = true;
        return "It's a tie!";
    }

    public String getUserWinnerResult() {
        gameOver = true;
        return "You win!";
    }

    public String getComputerWinnerResult() {
        gameOver = true;
        return "Computer wins!";
    }

    public boolean isGameOver() {
        return gameOver;
    }
}