import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.otus.AfterOne;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AfterOneTest {

    @ParameterizedTest
    @MethodSource("addPositiveTestParams")
    void positiveTest(List<Integer> oldList, List<Integer> newList){
        assertEquals(AfterOne.newList(oldList), newList);
    }


    public static Stream<Arguments> addPositiveTestParams() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 1, 2, 3, 1, 2, 3), List.of(2, 3)),
                Arguments.of(List.of(1, 5), List.of(5))
        );
    }

    @ParameterizedTest
    @MethodSource("addNegativeTestParams")
    void negativeTest(List<Integer> oldList){
        Assertions.assertThrows(RuntimeException.class, () -> AfterOne.newList(oldList),
                "Должно быть исключение входного массива без 1");
    }

    public static Stream<Arguments> addNegativeTestParams() {
        return Stream.of(
                Arguments.of(List.of(2, 2, 3, 2, 2, 3, 2, 2, 3)),
                Arguments.of(List.of(5)));

    }
}
