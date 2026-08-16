package connection;

import java.util.List;
import java.util.ArrayList;
import domm.*;
import java.sql.*;

public class DBBroker {
    Connection connection;
    
    public DBBroker()throws Exception{
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/chat2", "root", "root");
    }
    
    User login(User user)throws Exception{
        String q = "SELECT * FROM user WHERE email=? AND sifra=?";
        PreparedStatement ps = connection.prepareStatement(q);
        ps.setString(1, user.getEmail());
        ps.setString(2, user.getSifra());
        
        ResultSet rs = ps.executeQuery();
        if(rs.next()){
            user.setId(rs.getInt("id"));
            user.setIme(rs.getString("ime"));
            user.setPrezime(rs.getString("prezime"));
            
            System.out.println("Ulogovani: " + user.getEmail());
            return user;
        }
        
        throw new Exception("Korisnik ne postoji u bazi!");
    }
    
    List<User> getAllUsers()throws Exception{
        List<User> users = new ArrayList<>();
        
        String q = "SELECT * FROM user";
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(q);
        while(rs.next()){
            User u = new User(
                    rs.getInt("id"), 
                    rs.getString("ime"), 
                    rs.getString("prezime"), 
                    rs.getString("email"), 
                    null
            );
            users.add(u);
        }
        System.out.println("Uspesno vracene svi korisnici: "  + users.toString());
        return users;
    }
    /*
    String q = "SELECT * FROM user WHERE online='true'";
    String qq = "SELECT * FROM user WHERE online=1";

    qq (online=1) je taj koji radi ispravno.
    kolona online je tipa BOOLEAN, što je u MySQL-u samo alias za TINYINT(1) dakle broj, ne string. 
    Kad napišeš online='true', MySQL pokušava da string 'true' pretvori u broj da bi mogao da poredi sa numeričkom kolonom. 
    Pošto 'true' ne počinje ciframa, MySQL ga konvertuje u 0 (ne u 1 kako bi se očekivalo!). 
    To znači da bi q upit u praksi vraćao pogrešne redove (one gde je online=0), a ne one koji su stvarno online, bez ikakve poruke o grešci.

    online=1 radi jer se direktno poredi broj sa brojem 
    (a i online=TRUE bi isto tako radilo, jer je TRUE u MySQL-u takođe alias za 1).
    
    znaci 
        ili String q = "SELECT * FROM user WHERE online='TRUE'";
        ili String qq = "SELECT * FROM user WHERE online=1";

    */
    List<User> getOnlineUsers()throws Exception{
        List<User> onlineUsers = new ArrayList<>();
        
        String q = "SELECT * FROM user WHERE online=1";
        PreparedStatement ps = connection.prepareStatement(q);
        
        ResultSet rs = ps.executeQuery();
        while(rs.next()){
            User u = new User(
                    rs.getInt("id"), 
                    rs.getString("ime"), 
                    rs.getString("prezime"), 
                    rs.getString("email"), 
                    null
            );
            onlineUsers.add(u);
        }
        System.out.println("Uspesno vracene svi ONLINE korisnici: "  + onlineUsers.toString());
        return onlineUsers;
    }
    void setOnlineUser(User user) throws Exception {
        String q = "UPDATE user SET online = ? WHERE id = ?";
        
        try{
            PreparedStatement ps = connection.prepareStatement(q);
            ps.setBoolean(1, user.isOnline());
            ps.setInt(2, user.getId());
            ps.executeUpdate();
            
        } catch (Exception e) {
            System.out.println("Err updating: " + e.getMessage());
        }
    }
    void setOnline(int userId, boolean online) throws Exception {
        String q = "UPDATE user SET online = ? WHERE id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(q);
            ps.setBoolean(1, online);
            ps.setInt(2, userId);
            ps.executeUpdate();
            
        } catch (Exception e) {
            System.out.println("Err updating: " + e.getMessage());
        }
    }
    
    // SEND_MESSAGE,
    void sendMessage(Message msg)throws Exception{
        try{
            String q = "INSERT INTO messages (senderID, receiverID, tekst, vreme) VALUES (?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, msg.getPosiljalac().getId());
            ps.setInt(2, msg.getPrimalac().getId());
            ps.setString(3, msg.getTekst());
            ps.setTimestamp(4, Timestamp.valueOf(msg.getVreme()));
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                msg.setId(rs.getInt(1));
            }  
            System.out.println("Uspensno poslata poruka. Generisani kljuc poruke je: " + msg.getId());

        } catch (Exception e) {
            System.out.println("Error in sendMsg: "+ e.getMessage());
        }
    }
    
    
    // GET_MSG_HISTORY
    List<Message> getMessageHistory() throws Exception {
        List<Message> lista = new ArrayList<>();
        String q = "SELECT m.tekst, m.vreme, "
                 + "s.id AS sId, s.ime AS sIme, s.prezime AS sPrezime, s.email AS sEmail, "
                 + "r.id AS rId, r.ime AS rIme, r.prezime AS rPrezime, r.email AS rEmail "
                 + "FROM messages m "
                 + "JOIN user s ON m.senderID = s.id "
                 + "JOIN user r ON m.receiverID = r.id "
                 + "ORDER BY m.vreme ASC";
        
        Statement s = connection.createStatement();
        
        ResultSet rs = s.executeQuery(q);
        while (rs.next()) {
            User posiljalac = new User(
                    rs.getInt("sId"), 
                    rs.getString("sIme"), 
                    rs.getString("sPrezime"), 
                    rs.getString("sEmail"), 
                    null
            );
            User primalac = new User(
                    rs.getInt("rId"), 
                    rs.getString("rIme"), 
                    rs.getString("rPrezime"), 
                    rs.getString("rEmail"), 
                    null
            );
            
            lista.add(new Message(
                    posiljalac, 
                    primalac, 
                    rs.getString("tekst"), 
                    rs.getTimestamp("vreme").toLocalDateTime()
            ));
        }
        
        return lista;
    }
}
