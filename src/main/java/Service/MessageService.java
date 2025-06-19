package Service;

import DAO.AccountDAO;
import DAO.MessageDAO;
import Model.Message;

import java.util.List;

public class MessageService {
    //constructors
    public MessageDAO messageDAO;
    public AccountDAO accountDAO;

    public MessageService(){
        messageDAO = new MessageDAO();
        accountDAO = new AccountDAO();
    }

    public MessageService(MessageDAO messageDAO, AccountDAO accountDAO){
        this.messageDAO = messageDAO;
        this.accountDAO = accountDAO;
    }

    //methods
    public Message createMessage(Message message) {
        if (messageDAO.getMessageById(message.getMessage_id()) != null) return null;
        else if (message.message_text.isBlank()) return null;
        return messageDAO.insertMessage(message);
    }

    public List<Message> getAllMessages() {
        return messageDAO.getAllMessages();
    }

    public Message getMessageById(int messageId) {
        if (messageDAO.getMessageById(messageId) != null) return messageDAO.getMessageById(messageId);
        return null;
    }

    public Message deleteMessageById(int messageId) {
        if (messageDAO.getMessageById(messageId) != null) return messageDAO.deleteMessageById(messageId);
        return null;
    }

    public Message updateMessage(int messageId, String newText) {
        if (messageDAO.getMessageById(messageId) == null) return null;
        else if (newText.isBlank()) return null;
        return messageDAO.updateMessageText(messageId, newText);
    }

    public List<Message> getMessagesByAccountId(int accountId) {
        return messageDAO.getMessagesByAccountId(accountId);
    }
}

