package study;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SubStringTest {

    @Test
    void removeParentheses() {
        String input = "(1,2)";

        String actual = input.substring(1, input.length() - 1);
        assertThat(actual).isEqualTo("1,2");
    }
}

