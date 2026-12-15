package year2026.day6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Year2026Day6 {
  static void main() {
    String cwd = System.getProperty("user.dir") + "/src/main/java/year2026/day6";
    File file = new File(cwd + "/input.txt");

    // building the graph
    Map<Integer, List<Integer>> graph = new HashMap<>();
    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        String line = reader.nextLine();
        String[] nodeConnections = line.split("-");
        String mainNode = nodeConnections[0];
        String[] adjNodes = nodeConnections[1].split(",");

        Integer nodeId = Integer.parseInt(mainNode);
        for (String adjNode : adjNodes) {
          List<Integer> curr = graph.getOrDefault(nodeId, new ArrayList<>());
          Integer adjNodeId = Integer.parseInt(adjNode);
          curr.add(adjNodeId);
          graph.put(nodeId, curr);

          // adding the inversed dependency
          List<Integer> dep = graph.getOrDefault(adjNodeId, new ArrayList<>());
          dep.add(nodeId);
          graph.put(adjNodeId, dep);
        }
      }
    } catch (FileNotFoundException e) {
      System.out.println("error reading file");
      e.printStackTrace();
    }

    Queue<int[]> maxValues = new PriorityQueue<>((a, b) -> a[1] - b[1]);

    Set<Integer> nodes = graph.keySet();
    for (int startNode : nodes) {
      int[] dist = bfs(graph, startNode);
      maxValues.add(dist);
    }

    int min = maxValues.peek()[0];
    System.out.println("min " + min);
  }

  static int[] bfs(Map<Integer, List<Integer>> graph, int startNode) {
    Map<Integer, Integer> distances = new HashMap<>();
    Queue<Integer> q = new ArrayDeque<>();

    distances.put(startNode, 0);
    q.add(startNode);

    while (!q.isEmpty()) {
      Integer curr = q.poll();
      List<Integer> neighbours = graph.get(curr);
      for (Integer neighbour : neighbours) {
        if (!distances.containsKey(neighbour)) {
          distances.put(neighbour, distances.getOrDefault(curr, 0) + 1);
          q.add(neighbour);
        }
      }
    }

    return new int[]{startNode, Collections.max(distances.values())};
  }
}
