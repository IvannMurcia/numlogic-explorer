package controller;

import model.GameModel;
import model.Difficulty;
import view.GameView;

public class GameController {

    private GameModel model;
    private GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }

    public void startGame() {
    boolean playing = true;

    while (playing) {
        String name = view.requestPlayerName();
        Difficulty difficulty = view.requestDifficulty();
        model.startNewGame(name, difficulty);

        boolean guessed = false;

        while (!guessed) {
            String input = view.requestNumber();

            if (!model.isNumeric(input)) {
                view.showError();
                continue;
            }

            int number = Integer.parseInt(input);

            if (!model.isInRange(number)) {
                view.showOutOfRange(
                        model.getMinRange(),
                        model.getMaxRange()
                );
                continue;
            }

            int result = model.checkNumber(number);

            if (result == 0) {
                model.endGame();

                view.showSuccess(
                        model.getPlayerName(),
                        model.getAttempts()
                );

                view.showAnalytics(
                        model.getAttempts(),
                        model.getElapsedTimeSeconds(),
                        model.getEfficiency()
                );

                guessed = true;

            } else if (result < 0) {
                view.showHigher();
            } else {
                view.showLower();
            }
        }

        playing = view.askRestart();
    }
}
}
