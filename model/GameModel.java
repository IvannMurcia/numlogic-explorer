    package model;

    import java.util.Random;

    public class GameModel {

        private String playerName;
        private Difficulty difficulty;
        private int secretNumber;
        private int attempts;
        private DifficultyConfigLoader config;
        private long startTime;
        private long endTime;

        public GameModel(DifficultyConfigLoader config) {
            this.config = config;
        }

        public void startNewGame(String playerName, Difficulty difficulty) {
            this.playerName = playerName;
            this.difficulty = difficulty;
            this.attempts = 0;
            this.startTime = System.currentTimeMillis();

            int min = config.getMin(difficulty);
            int max = config.getMax(difficulty);

            Random random = new Random();
            secretNumber = random.nextInt(max - min + 1) + min;
        }

        public boolean isInRange(int number) {
            return number >= config.getMin(difficulty)
                && number <= config.getMax(difficulty);
        }

        public int checkNumber(int number) {
            attempts++;
            return Integer.compare(number, secretNumber);
        }
        public void endGame() {
            this.endTime = System.currentTimeMillis();
        }
        public long getElapsedTimeSeconds() {
            return (endTime - startTime) / 1000;
        }
        public double getEfficiency() {
            int rangeSize = config.getMax(difficulty) - config.getMin(difficulty) + 1;
            return ((double) attempts / rangeSize) * 100;
        }

        public int getAttempts() {
            return attempts;
        }

        public String getPlayerName() {
            return playerName;
        }
        public int getMinRange() {
        return config.getMin(difficulty);
        }

        public int getMaxRange() {
            return config.getMax(difficulty);
        }
        public boolean isNumeric(String input) {
        if (input == null || input.isBlank()) {
            return false;
        }
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    }
