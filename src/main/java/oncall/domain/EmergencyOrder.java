package oncall.domain;

import oncall.exception.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EmergencyOrder {
    private final List<String> weekDayOrder;
    private final List<String> holidayOrder;

    public EmergencyOrder(List<String> weekDayOrder, List<String> holidayOrder) {
        validate(weekDayOrder, holidayOrder);
        this.weekDayOrder = weekDayOrder;
        this.holidayOrder = holidayOrder;
    }

    private void validate(List<String> weekDayOrder, List<String> holidayOrder) {
        validateNameRange(weekDayOrder);
        validateNameRange(holidayOrder);

        validateDuplicate(weekDayOrder);
        validateDuplicate(holidayOrder);

        validateContains(weekDayOrder, holidayOrder);
        validateContains(holidayOrder, weekDayOrder);

        validateWorkerNumber(weekDayOrder);
    }

    private void validateDuplicate(List<String> order) {
        Set<String> myset = new HashSet<>(order);
        if (myset.size() != order.size()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }

    private void validateContains(List<String> Order1, List<String> Order2) {
        for (String name : Order1) {
            if (!Order2.contains(name)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
            }
        }
    }

    private void validateNameRange(List<String> order) {
        for (String name : order) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
            }
        }
    }

    private void validateWorkerNumber(List<String> order) {
        if (order.size() < 5 || order.size() > 35) {
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }

    public List<String> getWeekDayOrder() {
        return weekDayOrder;
    }

    public List<String> getHolidayOrder() {
        return holidayOrder;
    }
}
