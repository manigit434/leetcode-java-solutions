import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) {
            return result;
        }

        // BFS to find the shortest distance from beginWord to each word
        Map<String, Integer> dist = new HashMap<>();
        dist.put(beginWord, 0);

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        int wordLen = beginWord.length();
        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                int currDist = dist.get(curr);
                char[] chars = curr.toCharArray();

                for (int j = 0; j < wordLen; j++) {
                    char originalChar = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar) {
                            continue;
                        }
                        chars[j] = c;
                        String nextWord = new String(chars);

                        if (nextWord.equals(endWord)) {
                            found = true;
                        }

                        if (dict.contains(nextWord) && !dist.containsKey(nextWord)) {
                            dist.put(nextWord, currDist + 1);
                            queue.offer(nextWord);
                        }
                    }
                    chars[j] = originalChar;
                }
            }
        }

        // Backtrack from endWord to beginWord using only valid shortest-path steps
        if (found) {
            LinkedList<String> path = new LinkedList<>();
            path.add(endWord);
            backtrack(endWord, beginWord, dist, path, result);
        }

        return result;
    }

    private void backtrack(String curr, String beginWord, Map<String, Integer> dist,
                           LinkedList<String> path, List<List<String>> result) {
        if (curr.equals(beginWord)) {
            result.add(new ArrayList<>(path));
            return;
        }

        int currDist = dist.get(curr);
        char[] chars = curr.toCharArray();

        for (int j = 0; j < chars.length; j++) {
            char originalChar = chars[j];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == originalChar) {
                    continue;
                }
                chars[j] = c;
                String prevWord = new String(chars);

                if (dist.containsKey(prevWord) && dist.get(prevWord) == currDist - 1) {
                    path.addFirst(prevWord);
                    backtrack(prevWord, beginWord, dist, path, result);
                    path.removeFirst();
                }
            }
            chars[j] = originalChar;
        }
    }
}
