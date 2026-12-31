import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        Map<String, Integer> map = new HashMap<String, Integer>();
        
        for (String p : participant) {
            map.put(p, map.getOrDefault(p,0)+1);
        }        
        
        for (String c : completion) {
            map.put(c, map.getOrDefault(c,0)-1);
        }
        // System.out.print(map);
        
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            if (value == 1) answer = key;
        };
        
        return answer;
    }
}