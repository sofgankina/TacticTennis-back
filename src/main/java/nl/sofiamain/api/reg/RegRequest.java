package nl.sofiamain.api.reg;

import lombok.Data;
import lombok.ToString;
import lombok.extern.log4j.Log4j2;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
@Log4j2
@Data
public class RegRequest{
    String username;
    @ToString.Exclude
    String password;
    String sex;
    @JsonDeserialize(using = RegDateDeserializer.class)
    Date birthday;

    public static class RegDateDeserializer extends ValueDeserializer<Date> {
        private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        @Override
        public Date deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
            String date = p.getText();
            try {
                return sdf.parse(date);
            } catch (ParseException e) {
                log.error(e);
                return null;
            }
        }
    }
}
