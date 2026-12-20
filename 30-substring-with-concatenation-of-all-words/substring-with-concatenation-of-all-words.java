
import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> ans = new ArrayList<>();

        if (words.length == 0) return ans;

        int len = words[0].length();
        int n = words.length;

        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < len; i++) {

            int left = i;
            int count = 0;

            Map<String, Integer> seen = new HashMap<>();

            for (int right = i; right + len <= s.length(); right += len) {

                String word = s.substring(right, right + len);

                if (!map.containsKey(word)) {
                    seen.clear();
                    count = 0;
                    left = right + len;
                    continue;
                }

                seen.put(word, seen.getOrDefault(word, 0) + 1);
                count++;

                while (seen.get(word) > map.get(word)) {

                    String temp = s.substring(left, left + len);

                    seen.put(temp, seen.get(temp) - 1);

                    left += len;
                    count--;
                }

                if (count == n) {

                    ans.add(left);

                    String temp = s.substring(left, left + len);

                    seen.put(temp, seen.get(temp) - 1);

                    left += len;
                    count--;
                }
            }
        }

        return ans;
    }
}
