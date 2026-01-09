package oncall.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class EmergencyOrderTest {
    @Test
    void 근무자_이름_길이_예외() {
        List<String> weekDayOrder = List.of("asdfgef", "a", "b", "c", "d");
        List<String> holidayOrder = List.of("a", "b", "c", "d", "asdfgef");

        assertThatThrownBy(() -> new EmergencyOrder(weekDayOrder, holidayOrder))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 근무자_중복_예외(){
        List<String> weekDayOrder = List.of("asd", "a", "a", "c", "d");// a 중복
        List<String> holidayOrder = List.of("a", "b", "c", "d", "asd");

        assertThatThrownBy(() -> new EmergencyOrder(weekDayOrder, holidayOrder))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 평일_휴일_한번씩_근무가_안들어갈_경우(){
        List<String> weekDayOrder = List.of("asd", "a", "c", "d", "e");// b가 없음
        List<String> holidayOrder = List.of("a", "b", "c", "d", "asd", "e");

        assertThatThrownBy(() -> new EmergencyOrder(weekDayOrder, holidayOrder))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
