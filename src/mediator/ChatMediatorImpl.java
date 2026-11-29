package mediator;

import java.util.*;

public class ChatMediatorImpl implements ChatMediator {
    private final Map<String, ChatClientController> clients = new HashMap<>();

    @Override
    public void registerClient(ChatClientController client) {
        clients.put(client.getUsername(), client);
    }

    @Override
    public void sendMessage(String message, String sender, String recipient) {
        ChatClientController target = clients.get(recipient);
        if (target != null) {
            target.receiveMessage(sender, message);
        } else {
            ChatClientController source = clients.get(sender);
            if (source != null) {
                source.receiveSystemMessage("User “" + recipient + "” not found.");
            }
        }
    }

    @Override
    public Set<String> getOtherUsernames(String username) {
        Set<String> others = new HashSet<>(clients.keySet());
        others.remove(username);
        return others;
    }
}