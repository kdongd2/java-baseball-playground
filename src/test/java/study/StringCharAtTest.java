package study;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class StringCharAtTest {
    @Test
    void replace() {
        String input = "1,2";
        String[] actual = input.split(",");

        assertThat(actual).contains("1", "2");
        assertThat(actual).containsExactly("1","2");
    }
}
