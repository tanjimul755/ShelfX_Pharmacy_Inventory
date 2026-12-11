package util;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class ExpiryDateParser {
    private static final DateTimeFormatter[] MONTH_FORMATS = {
            DateTimeFormatter.ofPattern("MM/uuuu"), DateTimeFormatter.ofPattern("M/uuuu")
    };
    private static final DateTimeFormatter[] DAY_FORMATS = {
            DateTimeFormatter.ofPattern("dd/MM/uuuu"), DateTimeFormatter.ofPattern("d/M/uuuu")
    };

    private ExpiryDateParser() { } 

    public static YearMonth parse(String text) {
        for (DateTimeFormatter format : MONTH_FORMATS) {
            try {
                return YearMonth.parse(text, format);
            } catch (DateTimeParseException ignored) {
                
            }
        }

        for (DateTimeFormatter format : DAY_FORMATS) {
            try {
                return YearMonth.from(LocalDate.parse(text, format));
            } catch (DateTimeParseException ignored) {
                
            }
        }
        return null;
    }
}
