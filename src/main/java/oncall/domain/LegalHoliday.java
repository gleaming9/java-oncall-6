package oncall.domain;

import java.time.YearMonth;
import java.util.*;

public class LegalHoliday {
    private static final int YEAR = 2026;
    private static final String[] DAY_STRINGS = {"월", "화", "수", "목", "금", "토", "일"};
    private final Map<Integer, List<Integer>> legalHolidays;

    public LegalHoliday() {
        legalHolidays = new LinkedHashMap<>();
        legalHolidays.put(1, List.of(1));
        legalHolidays.put(3, List.of(1));
        legalHolidays.put(5, List.of(5));
        legalHolidays.put(6, List.of(6));
        legalHolidays.put(8, List.of(15));
        legalHolidays.put(10, List.of(3, 9));
        legalHolidays.put(12, List.of(25));
    }

    public List<Integer> whenWeekDayAndLegalHoliday(int month, String day) {
        YearMonth yearMonth = YearMonth.of(YEAR, month);
        int daysInMonth = yearMonth.lengthOfMonth();
        int dayIndex = List.of(DAY_STRINGS).indexOf(day);
        List<Integer> weekDayAndLegalHolidays = new ArrayList<>();

        for (int i = 1; i <= daysInMonth; i++) {
            // 평일에
            if (dayIndex >= 0 && dayIndex <= 4) {
                for(int legalDay : legalHolidays.getOrDefault(month,List.of())){
                    // 법정 공휴일 이라면,
                    if(i == legalDay){
                        weekDayAndLegalHolidays.add(i);
                    }
                }
            }

            dayIndex++;
            dayIndex %= 7;
        }

        return weekDayAndLegalHolidays;
    }

    public Map<Integer, List<Integer>> getLegalHolidays() {
        return legalHolidays;
    }
}
