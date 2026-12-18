class Solution {
    List<List<String>> ans = new ArrayList<>();
    HashMap<String, Integer> map = new HashMap<>();
    String begin;
    private void dfs(String word, List<String> seq) {
        if (word.equals(begin)) {
            List<String> temp = new ArrayList<>(seq);
            Collections.reverse(temp);
            ans.add(temp);
            return;
        }
        int steps = map.get(word);

        char[] arr = word.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            char original = arr[i];
            for (char ch = 'a'; ch <= 'z'; ch++) {
                arr[i] = ch;

                String newWord = new String(arr);

                if (map.containsKey(newWord) &&
                    map.get(newWord) == steps - 1) {

                    seq.add(newWord);

                    dfs(newWord, seq);

                    seq.remove(seq.size() - 1);
                }
            }

            arr[i] = original;
        }
    }

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList) {

        begin = beginWord;

        ans.clear();
        map.clear();

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return ans;
        }

        Queue<String> q = new LinkedList<>();

        q.add(beginWord);
        map.put(beginWord, 0);


        while (!q.isEmpty()) {

            String word = q.poll();

            int steps = map.get(word);

            char[] arr = word.toCharArray();

            for (int i = 0; i < arr.length; i++) {

                char original = arr[i];

                for (char ch = 'a'; ch <= 'z'; ch++) {

                    arr[i] = ch;

                    String newWord = new String(arr);

                    if (set.contains(newWord) &&
                        !map.containsKey(newWord)) {

                        map.put(newWord, steps + 1);

                        q.add(newWord);
                    }
                }

                arr[i] = original;
            }
        }


        if (map.containsKey(endWord)) {

            List<String> seq = new ArrayList<>();

            seq.add(endWord);

            dfs(endWord, seq);
        }

        return ans;
    }
}