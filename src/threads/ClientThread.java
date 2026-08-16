package threads;

import comm.Receiver;
import comm.Request;
import comm.Response;
import comm.Sender;
import connection.SrvController;
import domm.Message;
import domm.User;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.ArrayList;

public class ClientThread extends Thread{
    ServerThread server;
    Socket socket;
    Sender sender;
    Receiver receiver;
    User user;
    
    public ClientThread(ServerThread server, Socket socket) throws IOException{
        this.server = server;
        this.socket = socket;
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    @Override
    public void run(){
        try {
            while (!socket.isClosed()) {                
                Request req = (Request) receiver.receive();
                Response res = handleReq(req);
                sender.send(res);
            }
        } catch (Exception e) {
            System.out.println("run(): " + e.getMessage());
        }finally {
            // KLJUČNO: ovde se stiže i kad klijent normalno posalje LOGOUT
            // (posle cega ce socket.isClosed() postati true) i kad klijent
            // naglo padne (exception iz receiver.receive()). U oba slucaja
            // korisnika treba skinuti sa online liste.
            odjaviKorisnika();
            try{
                socket.close();
            }catch(Exception e){ e.printStackTrace(); }
        }
    }

    private Response handleReq(Request req) {
        Response res = new Response();
        
        try {
            switch (req.getOperation()) {
                case LOGIN:
                    user = handleLogin(req);
                    server.refreshUserTableOnline(user);
                    res.setResult(user);
                    break;
                    
                case LOGOUT:
                    String email = user.getEmail();
                    odjaviKorisnika();
                    res.setResult("Korisnik: "+ email + " je uspesno odjavljen!");
                    break;
                    
                case GET_USERS:
                    res.setResult(SrvController.getInstance().getAllUsers());
                    break;
                    
                case GET_ONLINE_USERS:
                    res.setResult(SrvController.getInstance().getOnlineUsers());
                    break;
                    
                case SEND_MESSAGE:
                    Message msg = (Message) req.getArgument();
                    SrvController.getInstance().sendMessage(msg);
                    res.setResult("Poruka poslata korisniku: " + msg.getPrimalac().getEmail());
                    break;
                    
                case GET_MSG_HISTORY:
                    res.setResult(SrvController.getInstance().getMessageHistory());
                    break;
                
                default:
                    throw new AssertionError();
            }
        } catch (Exception e) {
            System.out.println("handleReq() err: " + e.getMessage());    
        }
        
        return res;
    }
    
    private User handleLogin(Request req) throws Exception{
        User u = (User) req.getArgument();
        
        // ovo baca Exception ako kredencijali nisu dobri (radi baza)
        User ulogovani = SrvController.getInstance().login(u);

        // ovo baza ne može da zna, to je stanje servera
        if(server.isLogged(ulogovani))
            throw new Exception("Korisnik je vec ulogovan!");

        SrvController.getInstance().setOnline(ulogovani.getId(), true);
        ulogovani.setOnline(true); 
        this.user = ulogovani;
        System.out.println("User " + ulogovani.getEmail()+ " successfully logged!");
        return ulogovani;
    }

    private void odjaviKorisnika() {
        if (user == null) return; // nikad se nije ni ulogovao - nema sta da se cisti

        try {
            SrvController.getInstance().setOnline(user.getId(), false);
        } catch (Exception e) {
            System.out.println("odjaviKorisnika() err: " + e.getMessage());
        }
        
        server.clients.remove(this);
        server.refreshUserTableOffline(user);
        user = null;
    }
    
}
