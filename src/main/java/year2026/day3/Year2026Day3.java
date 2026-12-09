package year2026.day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Year2026Day3 {
  static void main() {
    String cwd = System.getProperty("user.dir");
    File file = new File(cwd + "/src/main/java/year2026/day3/input.txt");
    List<String[]> grid = new ArrayList<>();

    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        String line = reader.nextLine();
        String[] lineArr = line.split("");
        grid.add(lineArr);
      }

    } catch (FileNotFoundException e) {
      System.out.println("error reading the grid file");
      e.printStackTrace();
    }

    int n = grid.size();
    int m = grid.getFirst().length;
    int squares = 0;

    for (int i = 0; i < n - 1; i++) {
      for (int j = 0; j < m - 1; j++) {
        int k = i + 1;
        int l = j + 1;
        // expanding loop
        while (k < n && l < m) {
          int o = i;
          int p = j;
          int v = k;
          int h = l;
          // rotation loop on every square
          while (o < k && p < l) {
            String topLeft = grid.get(i)[p];
            String topRight = grid.get(o)[l];
            String bottomLeft = grid.get(v)[j];
            String bottomRight = grid.get(k)[h];
            if (topLeft.equals("#") && topRight.equals("#") && bottomLeft.equals("#") && bottomRight.equals("#")) {
              squares++;
            }
            o++;
            p++;
            v--;
            h--;
          }
          k++;
          l++;
        }
      }
    }
    System.out.println("squares " + squares);
  }
}
