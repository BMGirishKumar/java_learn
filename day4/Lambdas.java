package day4;

import java.util.ArrayList;
import java.util.List;

public class Lambdas {
    public static void main(String[] args) {
        Operation add = (a, b) -> a + b;
        Operation multiply = (a, b) -> a * b;
        Operation sub = (a, b) -> a - b;

        System.out.println(add.apply(2, 3));
        System.out.println(multiply.apply(2, 3));
        System.out.println(sub.apply(2, 3));

        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);

        System.out.println(nums.stream().filter(n -> n % 2 == 0).toList());
        System.out.println(nums.stream().map(n -> n * n).reduce(0, (a, b) -> a + b));
        System.out.println(nums.stream().filter(n -> n > 3).map(n -> n * 10).toList());
    }
}

interface Operation {
    int apply(int a, int b);
}