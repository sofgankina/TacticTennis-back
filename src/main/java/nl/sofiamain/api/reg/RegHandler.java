package nl.sofiamain.api.reg;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import lombok.extern.log4j.Log4j2;
import nl.sofiamain.api.auth.AuthRequest;
import nl.sofiamain.api.auth.AuthResponse;
import nl.sofiamain.db.DatabaseManager;
import nl.sofiamain.user.Authenticate;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

@Log4j2
public class RegHandler implements HttpHandler {
    ObjectMapper om = new ObjectMapper();
    Authenticate au = new Authenticate();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        log.debug("+handle");
        InputStream bodyIS = exchange.getRequestBody();
        String body = new String(bodyIS.readAllBytes(), StandardCharsets.UTF_8);
        RegRequest regRequest = om.readValue(body, RegRequest.class);
        log.trace("RegRequest: {}", regRequest);
        String hash = au.hash(regRequest.getUsername(), regRequest.getPassword());
        try {
            DatabaseManager.getInstance().userReg(regRequest.getUsername(), hash, regRequest.getSex(), new java.sql.Date(regRequest.getBirthday().getTime()));
        } catch (SQLException e) {
            log.error(e);
            throw new IOException(e);
        }
        log.debug("-handle");
    }
}

