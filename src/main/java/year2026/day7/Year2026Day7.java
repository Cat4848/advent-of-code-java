package year2026.day7;

import java.io.File;
import java.util.*;

public class Year2026Day7 {
  public Map<String, String> res = new HashMap<>();

  public void main() {
    Map<String, List<String>> binTree = new HashMap<>();

    String cwd = System.getProperty("user.dir") + "/src/main/java/year2026/day7";
    File file = new File(cwd + "/input.txt");

    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        String line = reader.nextLine();
        List<String> depNodes = new ArrayList<>();

        // "is at" will have length of 1
        // "between" will have length of 2
        // "from" will have length of 3
        if (line.contains("between")) {
          String partWithAnd = line.split(" between ")[1];
          String[] keysPart = partWithAnd.split(" and ");
          depNodes = List.of(keysPart);
        } else if (line.contains("from")) {
          String[] parts = line.split(" from ");

          String[] partWithIs = parts[0].split(" is ");
          String coordinates = partWithIs[1];

          depNodes = new ArrayList<>();
          depNodes.add(coordinates);
          depNodes.add(parts[1]);
          // just to get to length of 3
          depNodes.add("7");
        } else {
          int index = line.indexOf("at");
          // 2 for "at" and one for the space after it
          String coordinates = line.substring(index + 3);
          depNodes = new ArrayList<>();
          depNodes.add(coordinates);

          if (index == -1) {
            throw new Exception("is at branch: at keyword not found line");
          }
        }

        String key = line.split(" ")[0];
        if (!binTree.containsKey(key)) {
          binTree.put(key, depNodes);
        }
      }
    } catch (Exception e) {
      System.out.println("error -> " + e.getMessage());
      e.printStackTrace();
    }

    String shovelCoord = dfs(binTree, "SHOVEL");
    System.out.println("shovel coord " + shovelCoord);

  }

  public String dfs(Map<String, List<String>> binTree, String start) {
    List<String> dependency = binTree.get(start);
    try {
      switch (dependency.size()) {
        // "is at" operation
        case 1:
          res.put(start, dependency.getFirst());
          break;

        // "between" operation
        case 2:
          String firstCoord = dfs(binTree, dependency.get(0));
          String secondCoord = dfs(binTree, dependency.get(1));

          String[] firstCoordParts = firstCoord.split(",");
          String[] secondCoordParts = secondCoord.split(",");
          int xSum = Integer.parseInt(firstCoordParts[0]) + Integer.parseInt(secondCoordParts[0]);
          int ySum = Integer.parseInt(firstCoordParts[1]) + Integer.parseInt(secondCoordParts[1]);

          StringBuilder sb = new StringBuilder();
          sb.append(xSum / 2);
          sb.append(",");
          sb.append(ySum / 2);


          res.put(start, sb.toString());
          binTree.put(start, List.of(sb.toString()));
          break;
        // "from" operation
        case 3:
          String from = dependency.get(1);
          String fromCoord = dfs(binTree, from);
          String[] fromCoordParts = fromCoord.split(",");
          String xFrom = fromCoordParts[0];
          String yFrom = fromCoordParts[1];

          String coord = dependency.get(0);
          String[] coordParts = coord.split(",");
          String xCoord = coordParts[0];
          String yCoord = coordParts[0];

          int xNewCoord = Integer.parseInt(xFrom) + Integer.parseInt(xCoord);
          int yNewCoord = Integer.parseInt(yFrom) + Integer.parseInt(yCoord);
          StringBuilder sb1 = new StringBuilder();
          sb1.append(xNewCoord);
          sb1.append(",");
          sb1.append(yNewCoord);

          res.put(start, sb1.toString());
          break;
        default:
          throw new Exception("dep length not valid");
      }

    } catch (Exception e) {
      System.out.println("error caught while traversing tree -> " + e.getMessage());
      e.printStackTrace();
    }

    return res.get(start);
  }
}
