package client;

import comm.Operation;
import comm.Receiver;
import comm.Request;
import comm.Response;
import comm.Sender;
import domm.Message;
import domm.User;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

public class CliController {
    Socket socket;
    Sender sender;
    Receiver receiver;

    public CliController() throws IOException{
        socket = new Socket("localhost", 9000);
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }
    
    private Object sendReqReceiveRes(Operation operation, Object argument)throws Exception{
        Request req = new Request(operation, argument);
        sender.send(req);
        Response res = (Response) receiver.receive();
        if(res.getException() == null) return res.getResult();
        throw res.getException();
    }
    
    public User login(User user)throws Exception{
        return (User) sendReqReceiveRes(Operation.LOGIN, user);
    }
    public String logout(User user) throws Exception {
        return (String) sendReqReceiveRes(Operation.LOGOUT, user);
    }
    public List<User> getAllUsers()throws Exception{
        return (List<User>) sendReqReceiveRes(Operation.GET_USERS, null);
    }
    
    public List<User> getOnlineUsers()throws Exception{
        return (List<User>) sendReqReceiveRes(Operation.GET_ONLINE_USERS, null);
    }
//    public void sendMessage(Message msg)throws Exception{
//        sendReqReceiveRes(Operation.SEND_MESSAGE, msg);
//    }
    
    public String sendMessage(Message msg) throws Exception {
        return (String) sendReqReceiveRes(Operation.SEND_MESSAGE, msg);
    }
    public List<Message> getMessHistory() throws Exception {
        return (List<Message>) sendReqReceiveRes(Operation.GET_MSG_HISTORY, null);
    }

}
