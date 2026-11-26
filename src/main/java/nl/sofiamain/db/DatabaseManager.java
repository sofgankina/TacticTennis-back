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

}
