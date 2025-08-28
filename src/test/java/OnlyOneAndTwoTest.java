import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.otus.AfterOne;
import ru.otus.OnlyOneAndTwo;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OnlyOneAndTwoTest {

    @ParameterizedTest
    @MethodSource("addPositiveTestParams")
    void positiveTest(List<Integer> numberList, boolean isTrue){
        assertEquals(OnlyOneAndTwo.isTrue(numberList), isTrue);
    }


    public static Stream<Arguments> addPositiveTestParams() {
        return Stream.of(
                Arguments.of(List.of(1, 2), true),
                Arguments.of(List.of(1, 1), false),
                Arguments.of(List.of(1, 3), false),
                Arguments.of(List.of(1, 2, 2, 1), true)
        );
    }

}
