package oncall.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String MONTH_DAY_MESSAGE = "\n비상 근무를 배정할 월과 시작 요일을 입력하세요> ";
    private static final String WEEKDAY_ORDER_MESSAGE = "\n평일 비상 근무 순번대로 사원 닉네임을 입력하세요> ";
    private static final String HOLIDAY_ORDER_MESSAGE = "휴일 비상 근무 순번대로 사원 닉네임을 입력하세요> ";

    public static String getMonthDay(){
        System.out.printf(MONTH_DAY_MESSAGE);
        return Console.readLine();
    }

    public static String getWeekDayOrder(){
        System.out.printf(WEEKDAY_ORDER_MESSAGE);
        return Console.readLine();
    }

    public static String getHolidayOrder(){
        System.out.printf(HOLIDAY_ORDER_MESSAGE);
        return Console.readLine();
    }
}
