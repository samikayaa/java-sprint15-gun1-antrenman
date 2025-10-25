package q2;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(4);
        numbers.add(15);
        numbers.add(16);
        numbers.add(42);
        numbers.add(8);
        numbers.add(23);

        // 2. Collections.sort metodunu kullanarak sayıları sıralayın
        Collections.sort(numbers);

        for (int i : numbers) {
            System.out.println(i);
        }
    }
}
