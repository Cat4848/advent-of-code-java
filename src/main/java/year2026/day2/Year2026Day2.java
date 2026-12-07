package year2026.day2;

import java.util.HashMap;
import java.util.Map;

public class Year2026Day2 {
  static void main() {
    String s = "rgogvbvbrgbbrrovogvgovgoboobbooogrvogoovbgvvrbbgbgoovrbbvgobgrgbgrvorbovvbbbbbvobgrovoggbvogbgvggggorovbggbogovrrrogvbroovgvoobbgbgoobbggvbgoooggooboobgoorrrovobgbrvogvoggrbogrbovboooborvggvovrbobvooobvbgorobrbgvgobbogbbvvbooobooggobggobovoogvogobobbggbbbbobbbvboovrobrrvgovgrggobvvobrbvvvorbobvoboovrgrobvvoobvbrrbobvooobobovobrovobvvrbbbgvbbrvrovbobgrgvovoobrovrboogggvbboobbvgbbobrvvvorgooogbbggbbrggovgbrrvvrboggbbrbrrvovrbggogvvvvooogobovvggvrboggrgbrbogrvggbbbbbrroogobbgbovrbovovbboggboborbvrvrbgoobbbbobrbvvvgvrbvrvrgbvoobvvvvvbgvbbvbobvgbgvoroborrborrbrbgvobgobrborogbovrorgvgobogvrbvgvbbvgbvorogvobbggbrogooboobrgrbovvbbovgbbrrbgogoorrgbvovvogovogvbggggbbbvogobbgoorbvgvbvrvbbrgggbbrgvoovvgobbbvbogbvbovrgooboogvvbrbovoggrbooogrorgogbrgorrrorvovoovovoogrbgbgvbbbvrvgvobbbvrbgobboovrgvbooooovgboorogbbbbrrvgvgovbogroggbooorvvooovbboobrbbvoobrgbobovvvobooboogbrvvbbbrogrbobrggvborbbogboovoovbovrrobgovgbbbbrbvgrroobovbbrrboorvogobvoovrbbobbgbovbogbgovbrobrgooogrgrbrvvvgobbggorggvrobvgbbvvooogoovrbbvoogvooorv";
    int unoptimisedDistance = getDistance(s);

    String robotCommands = getOptimisedString(s);
    int optimisedDistance = getDistance(robotCommands);
  }

  private static String getOptimisedString(String s) {
    Map<Character, Integer> freq = new HashMap<>();
    for (int i = 0; i < s.length(); i++) {
      char curr = s.charAt(i);
      freq.put(curr, freq.getOrDefault(curr, 0) + 1);
    }

    char[] w = new char[]{'r', 'v', 'b', 'g', 'y', 'o'};
    StringBuilder st = new StringBuilder();
    for (Character c : w) {
      Integer count = freq.get(c);
      if (count != null) {
        st.repeat(c, count);
      }
    }
    return st.toString();
  }

  public static int getDistance(String s) {
    Map<Character, Integer> m = new HashMap<>();
    m.put('r', 1);
    m.put('o', 2);
    m.put('y', 3);
    m.put('g', 4);
    m.put('b', 5);
    m.put('v', 6);

    int res = 0;
    for (int i = 1; i < s.length(); i++) {
      int prev = m.get(s.charAt((i - 1)));
      int curr = m.get(s.charAt(i));
      if (curr > prev) {
        res += curr - prev;
      } else {
        res += 6 - (prev - curr);
      }
    }

    return res;
  }
}
