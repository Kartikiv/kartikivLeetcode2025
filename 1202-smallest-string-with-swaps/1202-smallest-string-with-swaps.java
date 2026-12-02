
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] arr = s.toCharArray();

        List<Integer>[] graph = new ArrayList[n];
        Arrays.setAll(graph, i -> new ArrayList<>());

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);
            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            List<Integer> indices = new ArrayList<>();
            List<Character> chars = new ArrayList<>();

            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(i);
            visited[i] = true;

            while (!queue.isEmpty()) {
                int node = queue.poll();

                indices.add(node);
                chars.add(arr[node]);

                for (int next : graph[node]) {
                    if (!visited[next]) {
                        visited[next] = true;
                        queue.add(next);
                    }
                }
            }

            Collections.sort(indices);
            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                arr[indices.get(j)] = chars.get(j);
            }
        }

        return new String(arr);
    }
}
