package year2026.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Year2026Day1 {
  static void main() {
    String cwd = System.getProperty("user.dir");
    File file = new File(cwd + "/src/main/java/year2026/day1" + "/input.txt");

    PriorityQueue<Map.Entry<String, Integer>> pGreatFirst = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
    PriorityQueue<Map.Entry<String, Integer>> pLowestFirst = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
    HashMap<String, Integer> freq = new HashMap<>();

    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        String line = reader.nextLine();
        freq.put(line, freq.getOrDefault(line, 0) + 1);
      }
    } catch (FileNotFoundException e) {
      System.out.println("error while reading file");
      e.printStackTrace();
    }

    Set<Map.Entry<String, Integer>> entries = freq.entrySet();
    pGreatFirst.addAll(entries);
    pLowestFirst.addAll(entries);

    Map.Entry<String, Integer> first = pGreatFirst.poll();
    Map.Entry<String, Integer> second = pGreatFirst.poll();
    Map.Entry<String, Integer> third = pGreatFirst.poll();
    int prod1 = Integer.parseInt(first.getKey()) * Integer.parseInt(second.getKey()) * Integer.parseInt(third.getKey());
    System.out.println("prod1 " + prod1);

    Map.Entry<String, Integer> last = pLowestFirst.poll();
    Map.Entry<String, Integer> beforeLast = pLowestFirst.poll();
    Map.Entry<String, Integer> beforeBeforeLast = pLowestFirst.poll();
    int prod2 = Integer.parseInt(last.getKey()) * Integer.parseInt(beforeLast.getKey()) * Integer.parseInt(
            beforeBeforeLast.getKey());
    System.out.println("prod 4 " + prod2);
  }
}
