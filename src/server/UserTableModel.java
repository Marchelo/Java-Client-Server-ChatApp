package server;

import domm.User;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class UserTableModel extends AbstractTableModel{
    List<User> users = new ArrayList<>();
    String[] cols = {"Ime","Prezime","Status"};

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    @Override
    public int getRowCount() {
        return users.size();
    }

    @Override
    public int getColumnCount() {
        return cols.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return cols[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        User u = users.get(rowIndex);
        switch (columnIndex) {
            case 0: return u.getIme();
            case 1: return u.getPrezime();
            case 2: return u.isOnline() ? "ONLINE" : "Offline";
                
            default:
                throw new AssertionError();
        }
    }
    
    public void setUserOnline(User user){
        for (User u : users) {
            if(u.getEmail().equals(user.getEmail())){
                u.setOnline(true);
            }
        }
        
        fireTableDataChanged();
    }
    public void setUserOffline(User user){
        for (User u : users) {
            if(u.getEmail().equals(user.getEmail())){
                u.setOnline(false);
            }
        }
        
        fireTableDataChanged();
    }
    public void setOnlineUsers(List<User> onlineUsers) {
        for (User u : users) {
            u.setOnline(false);

            for (User online : onlineUsers) {
                if (u.getId() == online.getId()) {
                    u.setOnline(true);
                    break;
                }
            }
        }

        fireTableDataChanged();
    }
}
