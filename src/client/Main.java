package client;

import domm.Message;
import domm.User;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.JOptionPane;
import server.UserTableModel;

public class Main extends javax.swing.JFrame {
    User user;
    CliController conn;

    List<User> listUsers;    
    User selectedUser; // korisnik trenutno izabran u combo boxu
    
    MessageTableModel msgModel = new MessageTableModel();
    List<Message> istorija;
    
    public Main(User user, CliController conn) {
        this.user = user;
        this.conn = conn;
        initComponents();
        setLocationRelativeTo(this);
        setTitle("Ulogovani: " + user.getEmail());
        
        fillCombo();
        fillMessageHistory();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblIstorijaPoruka = new javax.swing.JTable();
        btnOsvezi = new javax.swing.JButton();
        odjava = new javax.swing.JButton();
        comboUsers = new javax.swing.JComboBox<>();
        posalji = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtPoruka = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblIstorijaPoruka.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblIstorijaPoruka);

        btnOsvezi.setText("Osvezi");
        btnOsvezi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOsveziActionPerformed(evt);
            }
        });

        odjava.setText("Odjavi se");
        odjava.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                odjavaActionPerformed(evt);
            }
        });

        comboUsers.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboUsersActionPerformed(evt);
            }
        });

        posalji.setText("Posalji");
        posalji.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                posaljiActionPerformed(evt);
            }
        });

        txtPoruka.setColumns(20);
        txtPoruka.setRows(5);
        jScrollPane2.setViewportView(txtPoruka);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(508, 508, 508)
                        .addComponent(odjava))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(comboUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnOsvezi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 524, Short.MAX_VALUE)
                                .addComponent(posalji))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1)))))
                .addGap(42, 42, 42))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOsvezi)
                    .addComponent(posalji))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(odjava)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnOsveziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOsveziActionPerformed
        fillMessageHistory();
        fillCombo();
    }//GEN-LAST:event_btnOsveziActionPerformed

    private void odjavaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_odjavaActionPerformed
        try {
            conn.logout(user);
            System.out.println("Korisnik: " + user.getEmail() + " je uspesno izlogovan!");
            this.dispose();

        } catch (Exception e) {
            System.out.println("odjava; " + e.getMessage());
        }
    }//GEN-LAST:event_odjavaActionPerformed

    private void comboUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboUsersActionPerformed
        // 2. KORAK: napravis da je moguce da se odabere korisnik kome ce se slati poruka
        int index = comboUsers.getSelectedIndex();
        if(index == -1) return;
        selectedUser = listUsers.get(index);
    }//GEN-LAST:event_comboUsersActionPerformed

    private void posaljiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_posaljiActionPerformed
        // 3. KORAK: napravis funkcionalnost za slanje poruke
        if(selectedUser == null){
            JOptionPane.showMessageDialog(this, "Izaberite korisnika iz liste!");
            return;
        }
        String tekst = txtPoruka.getText().trim();
        if(tekst.isEmpty()) return;
        
        try {
            Message msg = new Message(user, selectedUser, tekst, LocalDateTime.now());
            conn.sendMessage(msg);
            txtPoruka.setText("");
            fillMessageHistory();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Greska pri slanju: " + e.getMessage());
        }
    }//GEN-LAST:event_posaljiActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnOsvezi;
    private javax.swing.JComboBox<String> comboUsers;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton odjava;
    private javax.swing.JButton posalji;
    private javax.swing.JTable tblIstorijaPoruka;
    private javax.swing.JTextArea txtPoruka;
    // End of variables declaration//GEN-END:variables
    
    private void fillCombo(){
        try { // 1. KORAK: ovom funkcijom napunis comboBox sa emailovima korisnika
            listUsers = conn.getOnlineUsers();
            comboUsers.removeAllItems();
            for (User usr : listUsers) {
//                if (!usr.getEmail().equals(user.getEmail())) { // da ne moze korisnik samom sebi da posalje poruku
//                }
                comboUsers.addItem(usr.getEmail());
            }
        } catch (Exception e) {
            System.out.println("Err filling combo: " + e.getMessage());
        } 
    }
    
    private void fillMessageHistory() {
        try { // 0. KORAk: napravis funkciju za punjenje istorije poruka
            istorija = conn.getMessHistory();
            msgModel.setPoruke(istorija);
            msgModel.fireTableDataChanged();
            tblIstorijaPoruka.setModel(msgModel);
        } catch (Exception e) {
            System.out.println("Err with filling table: " + e.getMessage());
        }
    }
}
