package connection;

import domm.Message;
import domm.User;
import java.util.List;

public class SrvController {
    private static SrvController instance;
    private DBBroker broker;

    public static SrvController getInstance() {
        if(instance == null) instance=new SrvController();
        return instance;
    }
    
    public User login(User user)throws Exception{
        broker= new DBBroker();
        return broker.login(user);
    }
    public List<User> getAllUsers()throws Exception{
        broker=new DBBroker();
        return broker.getAllUsers();
    }
    
    public void setOnline(int userId, boolean online) throws Exception {
        broker = new DBBroker();
        broker.setOnline(userId, online);
    }
    
    public List<User> getOnlineUsers()throws Exception{
        broker= new DBBroker();
        return broker.getOnlineUsers();
    }
    public void sendMessage(Message msg)throws Exception{
        broker = new DBBroker();
        broker.sendMessage(msg);
    }
    public List<Message> getMessageHistory() throws Exception {
        broker = new DBBroker();
        return broker.getMessageHistory();
    }
}
