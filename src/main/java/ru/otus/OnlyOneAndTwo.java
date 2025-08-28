package ru.otus;

import java.util.List;

public class OnlyOneAndTwo {
    public static void main(String[] args) {
        boolean isTrue = isTrue(List.of(2, 2, 1));
    }

    public static boolean isTrue(List<Integer> numberList) {
        for (int s : numberList) {
            if (s != 1 && s != 2) {
                return false;
            }

        }

        if((!numberList.contains(1))||(!numberList.contains(2))){
            return false;
        }
        return true;
    }

}
