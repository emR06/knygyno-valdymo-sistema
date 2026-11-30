package knygui.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {
	private static final String DATE_PATTERN = "yyyy.MM.dd"; //date pattern
	private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_PATTERN); //date formatter
	
	//lets format this shit
	public static String format(LocalDate date) {
        if (date == null) {
            return null;
        }
        return DATE_FORMATTER.format(date);
    }
	
	//lets parse this shit
	public static LocalDate parse(String dateString) {
        try {
        	return DATE_FORMATTER.parse(dateString, LocalDate::from);
        } catch (DateTimeParseException e) {
        	e.printStackTrace();
            return null;
        }
    }
	
	//did we parse it yet?
	public static boolean validDate(String dateString) {
    	return DateUtil.parse(dateString) != null;
    }
}
