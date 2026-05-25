package org.example.vtibackenddtn2509usermanagement.common;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class InstantDateDeserializer extends JsonDeserializer<Instant>
{
    private static final ZoneId VIETNAM_ZONE = ZoneId.of("Asia/Ho_Chi_Minh");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Instant deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException
    {
        String value = jsonParser.getText();
        if (value == null || value.isBlank())
        {
            return null;
        }

        return LocalDate.parse(value, DATE_FORMATTER)
                .atStartOfDay(VIETNAM_ZONE)
                .toInstant();
    }
}
