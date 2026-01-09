package oncall.controller;

import oncall.domain.EmergencyOrder;
import oncall.domain.LegalHoliday;
import oncall.domain.StartMonthDay;
import oncall.domain.WorkSchedule;
import oncall.service.CalculateScheduleService;
import oncall.service.CreateService;
import oncall.view.InputView;
import oncall.view.OutputView;

public class OncallController {
    CreateService createService = new CreateService();
    CalculateScheduleService calculateScheduleService = new CalculateScheduleService();
    public void run(){
        LegalHoliday legalHoliday = createService.createLegalHoliday();
        StartMonthDay startMonthDay = setUpStartMonthDay();
        EmergencyOrder emergencyOrder = setUpEmergencyOrder();

        WorkSchedule workSchedule = calculateScheduleService.createWorkSchedule(legalHoliday,startMonthDay,emergencyOrder);
        OutputView.printSchedule(workSchedule,startMonthDay,legalHoliday);
    }

    private StartMonthDay setUpStartMonthDay(){
        try{
            String input = InputView.getMonthDay();
            return createService.createStartMonthDay(input);
        }catch (IllegalArgumentException e){
            OutputView.printError(e.getMessage());
            return setUpStartMonthDay();
        }
    }

    private EmergencyOrder setUpEmergencyOrder(){
        try{
            String weekdayInput = InputView.getWeekDayOrder();
            String holidayInput = InputView.getHolidayOrder();
            return createService.createEmergencyOrder(weekdayInput,holidayInput);
        }catch (IllegalArgumentException e){
            OutputView.printError(e.getMessage());
            return setUpEmergencyOrder();
        }
    }
}
