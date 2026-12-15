package arrayandhashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
// import java.util.Map;

public class P0049GroupAnagrams {
    /* 
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(groups.values());
    }
    */

    /* 
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String str : strs) {
            byte[] str_bytes = new byte[26];

            for (int i = 0; i < strs.length; i++) {
                str_bytes[str.charAt(i) - 'a']++;
            }

            String key = new String(str_bytes);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(groups.values());
    }
    */

    // Sorting way (faster on LeetCode btw)
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> groups = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            if (!groups.containsKey(sorted)) {
                List<String> group = new ArrayList<>();
                group.add(strs[i]);

                groups.put(sorted, group);
            } else {
                groups.get(sorted).add(strs[i]);
            }
        }

        List<List<String>> result = new ArrayList<>();
        for (List<String> group : groups.values()) {
            result.add(group);
        }
        return result;
    }

    // Local test runner
    public static void main(String[] args) {
        P0049GroupAnagrams solution = new P0049GroupAnagrams();
        String[] strs = new String[] { "eat", "tea", "tan", "ate", "nat", "bat" };
        List<List<String>> result = solution.groupAnagrams(strs);
        System.out.println(result);
    }
}
