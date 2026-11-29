package mediator;

import javafx.application.Application;
import javafx.stage.Stage;

public class ChatApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        ChatMediator mediator = new ChatMediatorImpl();

        String[] usernames = {"Alice", "Bob", "Charlie"};
        for (String username : usernames) {
            Stage clientStage = new Stage();
            new ChatClientController(username, mediator, clientStage);
            clientStage.show();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}