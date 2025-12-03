package study;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CharAtTest {

    @Test
    @DisplayName("문자열의 특정 위치 문자를 charAt()으로 가져올 수 있다.")
    void charAtSuccessTest() {
        String input = "abc";

        char actual = input.charAt(0);

        assertThat(actual).isEqualTo('a');
    }

    @Test
    @DisplayName("charAt() 사용 시 범위를 벗어나면 StringIndexOutOfBoundException이 발생한다.")
    void charAtExceptionTest() {
        String input = "abc";

        assertThatThrownBy(() -> input.charAt(5))
                .isInstanceOf(StringIndexOutOfBoundsException.class);
    }
}
