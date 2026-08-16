# Chat App

A client-server chat application built in Java (Swing GUI + sockets). The
server accepts multiple simultaneous clients (up to a configured maximum),
users log in with email and password, see a list of currently online
users, and exchange messages in real time. All messages are persisted in
a database, so the full conversation history is delivered on every login.

## Project structure

- `comm` — protocol classes (Request, Response, Sender, Receiver, Operation)
- `domm` — domain models (User, Message)
- `connection` — database access (DBBroker, SrvController)
- `threads` — server-side networking logic (ServerThread, ClientThread)
- `server` — server GUI (ServerForm, UserTableModel)
- `client` — client GUI (Login, Main, CliController, MessageTableModel)

## Database setup (MySQL)

1. Start a MySQL server (this project expects it on port **3307**).
or you can just change it to yours port in DBB line:
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/chat2", "root", "root");
   
3. Create the database:
   ```sql
   CREATE DATABASE chat2;
   ```
4. Create the tables:
   ```sql
   USE chat2;

   CREATE TABLE user (
     id INT PRIMARY KEY AUTO_INCREMENT,
     ime VARCHAR(100) NOT NULL,
     prezime VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL,
     sifra VARCHAR(100) NOT NULL,
     online BOOLEAN
   );

   CREATE TABLE messages (
     id INT AUTO_INCREMENT PRIMARY KEY,
     sender_id INT NOT NULL,
     receiver_id INT NOT NULL,
     tekst VARCHAR(1000) NOT NULL,
     vreme DATETIME NOT NULL,
     FOREIGN KEY (sender_id) REFERENCES user(id),
     FOREIGN KEY (receiver_id) REFERENCES user(id)
   );
   ```
5. Insert a few test users:
   ```sql
   INSERT INTO user (ime, prezime, email, sifra, online) VALUES
   ('Marko','Marko','marko','123', FALSE),
   ('Pera','Pera','pera','123', FALSE),
   ('Ana','Ana','ana','123', FALSE),
   ('Tea','Tea','tea','123', FALSE);
   ```
6. Check the connection settings in `DBBroker.java`
   (`jdbc:mysql://localhost:3307/chat2`, user/password: `root`/`root`)
   — update them if your local MySQL instance is configured differently.
7. Add the MySQL JDBC driver (`mysql-connector-j`) to the project's classpath.

## Server configuration

An `app.config` file must exist in the project root:
```
max_broj_klijenata=5
```
This sets the maximum number of clients that can be connected at the same time.

## Running the app

1. Run `server.ServerForm` and click **Start server**.
2. Run `client.Login` (can be run multiple times, for multiple clients)
   and log in with one of the test accounts (e.g. `ana` / `123`).
3. After login: the combo box shows online users, and the table shows the
   message history. Pick a user from the combo box, type a message, and
   send it — the recipient sees it instantly, no refresh needed.
4. The **Logout** button logs the user out; the server immediately
   updates the online users list for every other connected client.
