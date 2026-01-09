package oncall.domain;

import oncall.exception.ErrorMessage;

public class StartMonthDay {
    private static final String[] DAY_STRINGS = {"월", "화", "수", "목", "금", "토", "일"};
    private final int month;
    private final String day;

    public StartMonthDay(int month, String day) {
        validate(month, day);
        this.month = month;
        this.day = day;
    }

    private void validate(int month, String day) {
        validateMonthRange(month);
        validateDay(day);
    }

    private void validateMonthRange(int month){
        if (month < 1 || month > 12){
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }

    private void validateDay(String day){
        for(String oneDay : DAY_STRINGS){
            if(oneDay.equals(day)){
                return;
            }
        }
        throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
    }

    public int getMonth() {
        return month;
    }

    public String getDay() {
        return day;
    }
}
