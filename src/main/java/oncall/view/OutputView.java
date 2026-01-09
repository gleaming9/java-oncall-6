package oncall.view;

import oncall.domain.LegalHoliday;
import oncall.domain.StartMonthDay;
import oncall.domain.WorkSchedule;

import java.time.YearMonth;
import java.util.List;

public class OutputView {
    private static final String LINE_SEPARATOR = System.lineSeparator();

    private static final String LINE_FORMAT = "%d월 %d일 %s %s" + LINE_SEPARATOR;
    private static final String LINE_FORMAT_LEGAL_HOLIDAY = "%d월 %d일 %s (휴일) %s" + LINE_SEPARATOR;
    private static final int YEAR = 2026;
    private static final String[] DAY_STRINGS = {"월", "화", "수", "목", "금", "토", "일"};

    public static void printSchedule(WorkSchedule workSchedule, StartMonthDay startMonthDay, LegalHoliday legalHoliday){
        int month = startMonthDay.getMonth();
        String day = startMonthDay.getDay();
        List<Integer> legalHolidayList = legalHoliday.whenWeekDayAndLegalHoliday(month, day);

        YearMonth yearMonth = YearMonth.of(YEAR, month);
        int daysInMonth = yearMonth.lengthOfMonth();
        int dayIndex = List.of(DAY_STRINGS).indexOf(day);

        int i = 1;
        for(String name : workSchedule.getWorkScheduleList()){
            if(legalHolidayList.contains(i)){
                System.out.printf(LINE_FORMAT_LEGAL_HOLIDAY, month, i, DAY_STRINGS[dayIndex], name);
                i++;
                dayIndex++;
                dayIndex %= 7;
                continue;
            }
            System.out.printf(LINE_FORMAT, month, i, DAY_STRINGS[dayIndex], name);
            i++;
            dayIndex++;
            dayIndex %= 7;
        }
    }

    public static void printError(String message){
        System.out.println(message);
    }
}
