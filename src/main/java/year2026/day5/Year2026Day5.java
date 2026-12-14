package year2026.day5;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class Year2026Day5 {
  static void main() {
    List<Function<Long, Long>> buttons = List.of(
//      [*6]
            n -> n * 6,
//      [4]
            n -> n == 0 ? 4 : n * 10 + 4,
//      [oct]
            n -> Long.parseLong(Long.toOctalString(n)),
//      [7]
            n -> n == 0 ? 7 : n * 10 + 7,
//      [bksp]
            n -> n / 10,
//      [*9]
            n -> n * 9,
//      [1->9]
            n -> Long.parseLong(Long.toString(n).replace('1', '9')),
//      [/2]
            n -> n / 2,
//      [0->9]
            n -> Long.parseLong(Long.toString(n).replace('0', '9'))
                                                );

    Set<Long> current = new HashSet<>();
    current.add(0L);

    Set<Long> allResults = new HashSet<>();
    allResults.add(0L);

    for (int i = 1; i <= 3; i++) {
      Set<Long> next = new HashSet<>();
      for (long number : current) {
        for (Function<Long, Long> button : buttons) {
          long result = button.apply(number);
          next.add(result);
        }
      }
      allResults.addAll(next);
      current = next;
    }

    long sum = allResults.stream().mapToLong(Long::longValue).sum();
    System.out.println("sum " + sum);
  }
}
