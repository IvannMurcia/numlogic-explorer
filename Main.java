import controller.GameController;
import model.DifficultyConfigLoader;
import model.GameModel;
import view.GameView;

public class Main {
    public static void main(String[] args) {
        DifficultyConfigLoader config = new DifficultyConfigLoader();
        GameModel model = new GameModel(config);
        GameView view = new GameView();
        GameController controller = new GameController(model, view);

        controller.startGame();
    }
}
