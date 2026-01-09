package oncall.service;

import oncall.domain.EmergencyOrder;
import oncall.domain.LegalHoliday;
import oncall.domain.StartMonthDay;
import oncall.domain.WorkSchedule;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class CalculateScheduleService {
    private static final int YEAR = 2026;
    private static final String[] DAY_STRINGS = {"월", "화", "수", "목", "금", "토", "일"};

    public WorkSchedule createWorkSchedule(LegalHoliday legalHoliday, StartMonthDay startMonthDay,
                                           EmergencyOrder emergencyOrder) {
        List<String> workScheduleList = new ArrayList<>();
        List<String> weekOrder = emergencyOrder.getWeekDayOrder();
        List<String> holidayOrder = emergencyOrder.getHolidayOrder();

        YearMonth yearMonth = YearMonth.of(YEAR, startMonthDay.getMonth());
        int daysInMonth = yearMonth.lengthOfMonth();
        int dayIndex = List.of(DAY_STRINGS).indexOf(startMonthDay.getDay());
        List<Integer> legalHolidayList = legalHoliday
                .whenWeekDayAndLegalHoliday(startMonthDay.getMonth(), startMonthDay.getDay());

        int i = 0, j = 0;
        for (int k = 1; k <= daysInMonth; k++) {
            if (dayIndex >= 0 && dayIndex <= 4) {
                String name = weekOrder.get(i);
                workScheduleList.add(name);
                i++;
            }
            if (dayIndex == 5 || dayIndex == 6 || legalHolidayList.contains(k)) {
                String name = holidayOrder.get(j);
                workScheduleList.add(name);
                j++;
            }

            dayIndex++;
            dayIndex %= 7;
        }

        List<String> adjustSchedule = adjustContinuousWork(workScheduleList,legalHolidayList,daysInMonth,startMonthDay);
        return new WorkSchedule(startMonthDay.getMonth(), adjustSchedule);
    }

    private List<String> adjustContinuousWork(List<String> workScheduleList, List<Integer> legalHolidayList,
                                              int daysInMonth, StartMonthDay startMonthDay) {
        int dayIndex = List.of(DAY_STRINGS).indexOf(startMonthDay.getDay());

        for (int k = 2; k <= daysInMonth; k++) {
            String name = workScheduleList.get(k - 1);
            String prevName = workScheduleList.get(k - 2);
            if (Objects.equals(name, prevName)) {
                int nxtDay = getNextDay(k,dayIndex, isWeekday(dayIndex),daysInMonth);
                Collections.swap(workScheduleList,k,nxtDay);
            }

            dayIndex++;
            dayIndex %= 7;
        }

        return workScheduleList;
    }

    private boolean isWeekday(int dayIndex) {
        return dayIndex >= 0 && dayIndex <= 4;
    }

    // 다음 평일 혹은 공휴일을 찾는다.
    private int getNextDay(int k,int dayIndex, boolean isWeek, int daysInMonth) {
        k++;
        dayIndex++;
        dayIndex %= 7;

        for (; k <= daysInMonth; k++) {
            if (isWeekday(dayIndex) == isWeek) {
                return k;
            }
            dayIndex++;
            dayIndex %= 7;
        }
        return -1;
    }
}
