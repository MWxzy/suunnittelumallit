package mediator;

import java.util.Set;

public interface ChatMediator {
    void registerClient(ChatClientController client);
    void sendMessage(String message, String sender, String recipient);
    Set<String> getOtherUsernames(String username);
}