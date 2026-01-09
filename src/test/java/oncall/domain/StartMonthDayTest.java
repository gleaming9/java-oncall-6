package oncall.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class StartMonthDayTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 13, -1, 112})
    void 달_범위_예외(int month) {
        String day = "월";

        assertThatThrownBy(() -> new StartMonthDay(month, day))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"월월", "화요일", "abc", ""})
    void 요일_형식_예외(String day) {
        int month = 5;

        assertThatThrownBy(() -> new StartMonthDay(month, day))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
