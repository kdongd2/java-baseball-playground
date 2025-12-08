package study;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;
import static org.assertj.core.api.Assertions.assertThat;

public class StringCalculatorTest {

    @Test
    void full_scanner_and_logic_test() {

        //실제 입력처럼 Scanner가 읽을 값을 넣는다.
        //테스트에선 자동으로 실행이 되기 때문에 사람이 입력할 수 없다. 그래서 문자열을 줄테니까 그걸 입력처럼 읽어달라는 작업
        String input = "2 + 3 * 4 / 2";
        InputStream in = new ByteArrayInputStream(input.getBytes()); // input 문자열을 -> 바이트로 바꾸고 -> 입력 가능한 스트림으로 만든 것
        System.setIn(in); //Scanner는 원래 키보드 입력을 대기하지만 여기선 키보드 말고 가짜 입력을 읽으라는 코드로 변경

        // Scanner로 직접 입력 받음(실행 코드랑 동일한 방식)
        Scanner scanner = new Scanner(System.in);
        String value = scanner.nextLine();

        // split 로직 그대로 유지
        String[] values = value.split(" ");

        // 첫 숫자를 result에 저장
        int result = Integer.parseInt(values[0]);

        // 사칙연산 반복 로직 그대로
        for (int i = 1; i < values.length; i += 2) {
            String operator = values[i];
            int nextNumber = Integer.parseInt(values[i + 1]);

            switch (operator) {
                case "+":
                    result += nextNumber;
                    break;
                case "-":
                    result -= nextNumber;
                    break;
                case "*":
                    result *= nextNumber;
                    break;
                case "/":
                    result /= nextNumber;
                    break;
                default:
                    System.out.println("잘못된 연산자입니다.");
            }
        }


        assertThat(result).isEqualTo(10);
    }
}
