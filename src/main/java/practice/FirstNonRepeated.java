package practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeated {

    public static void main(String[] args) {
        String input = "automation";
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c : input.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        boolean found = false;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeated character: " + entry.getKey());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeated character");
        }
    }
}