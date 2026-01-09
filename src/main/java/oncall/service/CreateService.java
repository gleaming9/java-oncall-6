package oncall.service;

import oncall.domain.EmergencyOrder;
import oncall.domain.LegalHoliday;
import oncall.domain.StartMonthDay;
import oncall.exception.ErrorMessage;

import java.util.*;

public class CreateService {
    public LegalHoliday createLegalHoliday() {
        return new LegalHoliday();
    }

    public StartMonthDay createStartMonthDay(String input) {
        String[] inputStrings = input.split(",");
        int month = parseMonth(inputStrings[0]);
        String day = inputStrings[1];

        return new StartMonthDay(month, day);
    }

    public EmergencyOrder createEmergencyOrder(String weekInput, String holidayInput) {
        List<String> weekdayOrder = List.of(weekInput.split(","));
        List<String> holidayOrder = List.of(holidayInput.split(","));

        return new EmergencyOrder(weekdayOrder, holidayOrder);
    }

    private int parseMonth(String monthStr) {
        try {
            return Integer.parseInt(monthStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }
}
