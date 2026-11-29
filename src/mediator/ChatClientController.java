package mediator;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ChatClientController {
    private final String username;
    private final ChatMediator mediator;
    private final TextArea chatArea;
    private final TextField messageField;
    private final ComboBox<String> recipientBox;
    private final Stage stage;

    public ChatClientController(String username, ChatMediator mediator, Stage stage) {
        this.username = username;
        this.mediator = mediator;
        this.stage = stage;

        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);

        messageField = new TextField();
        messageField.setPromptText("Type a message…");

        recipientBox = new ComboBox<>();
        recipientBox.setPromptText("Recipient");

        Button sendButton = new Button("Send");
        sendButton.setOnAction(e -> sendMessage());

        HBox inputRow = new HBox(5, messageField, recipientBox, sendButton);
        VBox root = new VBox(10, chatArea, inputRow);
        root.setPadding(new javafx.geometry.Insets(10));

        stage.setScene(new Scene(root, 450, 350));
        stage.setTitle(username);

        mediator.registerClient(this);
        refreshRecipients();
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        String recipient = recipientBox.getValue();
        if (!message.isEmpty() && recipient != null) {
            mediator.sendMessage(message, username, recipient);
            chatArea.appendText("[" + username + " → " + recipient + "]: " + message + "\n");
            messageField.clear();
        }
    }

    public void receiveMessage(String sender, String message) {
        chatArea.appendText("[" + sender + " → " + username + "]: " + message + "\n");
    }

    public void receiveSystemMessage(String msg) {
        chatArea.appendText("[System]: " + msg + "\n");
    }

    private void refreshRecipients() {
        recipientBox.getItems().setAll(mediator.getOtherUsernames(username));
    }

    public String getUsername() {
        return username;
    }
}