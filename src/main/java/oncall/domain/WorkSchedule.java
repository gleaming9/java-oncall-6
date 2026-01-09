package oncall.domain;

import java.util.Collections;
import java.util.List;

public class WorkSchedule {
    private final int month;
    private List<String> workScheduleList;

    public WorkSchedule(int month, List<String> workScheduleList) {
        this.month = month;
        this.workScheduleList = workScheduleList;
    }

    public void swapSchedule(int index1, int index2) {
        Collections.swap(workScheduleList, index1, index2);
    }

    public int getMonth() {
        return month;
    }

    public List<String> getWorkScheduleList() {
        return workScheduleList;
    }
}
