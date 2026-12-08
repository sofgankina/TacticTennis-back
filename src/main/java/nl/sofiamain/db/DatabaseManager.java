package nl.sofiamain.db;
import lombok.extern.log4j.Log4j2;
import java.sql.*;
@Log4j2
public class DatabaseManager {
    private static  DatabaseManager instance = null;
    public static DatabaseManager getInstance() throws SQLException {
        log.debug("+getInstance()");
        if (instance == null){
            log.trace("Creating new instance");
            instance = new DatabaseManager();
        }
        log.debug("-getInstance()");
        return instance;
    }
    Connection connection;
    private DatabaseManager() throws SQLException {
        log.debug("+DatabaseManager()");
        connection = DriverManager.getConnection("jdbc:sqlite:C:/Users/sofia/IdeaProjects/TacticTennis-back/db/tactictennis.sqlite");
        log.debug("-DatabaseManager()");
    }
    public boolean userExists(String username, String hash) throws SQLException {
        log.debug("+userExists(): username={}, hash={}", username, hash);
        PreparedStatement statement = connection.prepareStatement("select * from user_accounts where username = ? and hash = ?");
        statement.setQueryTimeout(30);
        statement.setString(1, username);
        statement.setString(2, hash);
        ResultSet rs = statement.executeQuery();
        boolean result = rs.next();
        log.debug("-userExists(): {}", result);
        return result;
    }
    public void userReg(String username, String hash, String sex, Date birthday) throws SQLException{
        log.debug("+userReg(): username={}, hash={}, sex={}, birthday={}", username, hash, sex, birthday);
        PreparedStatement statement = connection.prepareStatement("select * from user_accounts where username = ?");
        statement.setQueryTimeout(30);
        statement.setString(1, username);
        ResultSet rs = statement.executeQuery();
        boolean usernameExists = rs.next();
        if (usernameExists){
            log.debug("-userReg(), username exists");
            return;
        }
        PreparedStatement insert = connection.prepareStatement("insert into user_accounts(username, sex, birthday, hash)\n" +
                "values(?, ?, ?, ?)");
        insert.setQueryTimeout(30);
        insert.setString(1, username);
        insert.setString(2, sex);
        insert.setDate(3, birthday);
        insert.setString(4, hash);
        insert.executeUpdate();
        log.debug("-userReg()");
    }
}
