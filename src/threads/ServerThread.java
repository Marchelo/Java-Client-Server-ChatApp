package threads;

import domm.User;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.ArrayList;
import java.util.Properties;
import server.UserTableModel;

public class ServerThread extends Thread{
    List<ClientThread> clients = new ArrayList<>();
    ServerSocket serverSocket;
    boolean running = true;
    public int maxCli;
    
    UserTableModel userModel;
    
    public ServerThread(UserTableModel userModel) throws Exception{
        this.userModel = userModel;
        Properties prop = new Properties();
        prop.load(new FileInputStream("app.config"));
        maxCli = Integer.parseInt(prop.getProperty("max_broj_klijenata"));
    }
    
    @Override
    public void run(){
        try {
            serverSocket = new ServerSocket(9000);
            
            while (running) {                
                Socket socket = serverSocket.accept();
                
                if(clients.size() >= maxCli){
                    System.out.println("server is full!");
                    socket.close();
                    continue;
                }
                
                ClientThread client = new ClientThread(this, socket);
                clients.add(client);
                client.start();
            }
        } catch (Exception e) {
            System.out.println("ServerThread: " + e.getMessage());
        }
    }

    public void stopServer() {
        running = false;
        try {
            if(serverSocket != null && !serverSocket.isClosed()){
                serverSocket.close();
            }
        } catch (Exception e) {
            System.out.println("stopServer: " + e.getMessage());
        }
    }
    
    public boolean isLogged(User user) throws IOException{
        for (ClientThread cli : clients) {
            if(cli.getUser() != null && cli.getUser().getId() == user.getId()){
                cli.socket.close();
                System.out.println("Korisnik sa tim id-jem je vec ulogovan!");
                return true;
            }
        }
        return false;
    }   
    
    public void refreshUserTableOnline(User user){
        userModel.setUserOnline(user);
    }
    public void refreshUserTableOffline(User user){
        userModel.setUserOffline(user);
    }
}
