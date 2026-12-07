package practice;

import java.util.HashMap;
import java.util.Map;

public class CharCount {

    public static void main(String[] args)
    {
        String input = "automation";
        HashMap<Character,Integer> map = new HashMap<>();

        for(char i:input.toCharArray())

        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Character,Integer> m: map.entrySet())
                {
                    System.out.println(m.getKey() + " : "+m.getValue());
                }




    }

}
