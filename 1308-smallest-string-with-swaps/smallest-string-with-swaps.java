class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] arr = s.toCharArray();

        List<List<Integer>> ls = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ls.add(new ArrayList<>());
        }
        for (List<Integer> a : pairs) {
            int p = a.get(0);
            int q = a.get(1);
            ls.get(p).add(q);
            ls.get(q).add(p);
        }

        boolean[] visited = new boolean[n];
        List<Integer> comp = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (visited[i])
                continue;

            comp.clear();
            stack.push(i);
            visited[i] = true;
            while (!stack.isEmpty()) {
                int cur = stack.pop();
                comp.add(cur);
                for (int nxt : ls.get(cur)) {
                    if (!visited[nxt]) {
                        visited[nxt] = true;
                        stack.push(nxt);
                    }
                }
            }

            Collections.sort(comp);
            char[] chars = new char[comp.size()];
            for (int k = 0; k < comp.size(); k++) {
                chars[k] = arr[comp.get(k)];
            }
            Arrays.sort(chars);

            for (int k = 0; k < comp.size(); k++) {
                arr[comp.get(k)] = chars[k];
            }
        }

        return new String(arr);
    }
}