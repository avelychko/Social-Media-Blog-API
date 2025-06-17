package DAO;

import Util.ConnectionUtil;
import Model.Message;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public Message insertMessage(Message message) {
        return null;
    }

    public List<Message> getAllMessages() {
        return null;
    }

    public Message getMessageById(int id) {
        return null;
    }

    public Message deleteMessageById(int id) {
        return null;
    }

    public Message updateMessageText(int messageId, String newText) {
        return null;
    }

    public List<Message> getMessagesByAccountId(int accountId) {
        return null;
    }
}
