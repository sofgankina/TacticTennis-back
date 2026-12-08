package nl.sofiamain.api.auth;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import lombok.extern.log4j.Log4j2;
import nl.sofiamain.db.DatabaseManager;
import nl.sofiamain.user.Authenticate;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

@Log4j2
public class AuthHandler implements HttpHandler {
    ObjectMapper om = new ObjectMapper();
    Authenticate au = new Authenticate();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        log.debug("+handle");
        InputStream bodyIS = exchange.getRequestBody();
        String body = new String(bodyIS.readAllBytes(), StandardCharsets.UTF_8);
        AuthRequest authRequest = om.readValue(body, AuthRequest.class);
        log.trace("AuthRequest: {}", authRequest);

        String hash = au.hash(authRequest.username(), authRequest.password());
        boolean userexists = false;
        try {
            userexists = DatabaseManager.getInstance().userExists(authRequest.username(), hash);
        } catch (SQLException e) {
            log.error(e);
            throw new IOException(e);
        }

        AuthResponse response;
        if (userexists){
            response = new AuthResponse(authRequest.username(), true, "success");
        }
            else {
            response = new AuthResponse(authRequest.username(), false, "not success");
        }
        String responseStr = om.writeValueAsString(response);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin:", "*");
        exchange.sendResponseHeaders(200, responseStr.getBytes(StandardCharsets.UTF_8).length);
        exchange.getResponseBody().write(responseStr.getBytes(StandardCharsets.UTF_8));
        exchange.close();
        log.debug("-handle");

    }
}





//        log.debug("+main(): args={}", args);
//        log.trace("Declaring variable authenticate of class Authenticate");
//        Authenticate authenticate;
//        log.trace("Initializing variable authenticate with a new instance of class Authenticate");
//        authenticate = new Authenticate();
//        log.trace("Declaring variable username of class String and initializing it with value \"username\"");
//        String username = "username";
//        log.trace("Declaring variable password of class String and initializing it with value \"password\"");
//        String password = "password";
//        log.trace("Calling method hash() of object authenticate");
//        authenticate.hash(username, password);
//        log.debug("-main()");