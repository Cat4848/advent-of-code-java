package year2026.day4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Year2026Day4 {
  public void main() {
    String cwd = System.getProperty("user.dir") + "/src/main/java/year2026/day4";
    File file = new File(cwd + "/input.txt");

    List<String> barcodes = new ArrayList<>();
    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        String line = reader.nextLine();
        barcodes.add(line);
      }
    } catch (FileNotFoundException e) {
      System.out.println("error reading file");
      e.printStackTrace();
    }

    int res = 0;
    boolean every = true;
    for (String barcode : barcodes) {
      int n = barcode.length();
      for (int i = 1; i < n; i++) {
        for (int j = 0; j < n; j++) {
          char prev = barcode.charAt(j);
          for (int k = j + i; k < n; k += i) {
            char next = barcode.charAt(k);
            if (prev != '?' && next != '?' && prev != next) {
              every = false;
              break;
            }
          }
          if (!every) {
            break;
          }
        }
        if (every) {
          res += i;
        }
      }
    }
    System.out.println("res " + res);
  }
}
