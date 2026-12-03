class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = groupId++;
        }

        List<List<Integer>> itemGraph = new ArrayList<>(), groupGraph = new ArrayList<>();
        int[] itemIn = new int[n], groupIn = new int[groupId];
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        for (int i = 0; i < groupId; i++) groupGraph.add(new ArrayList<>());

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIn[curr]++;
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIn[group[curr]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIn);
        List<Integer> groupOrder = topoSort(groupGraph, groupIn);
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < groupId; i++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) buckets.get(group[item]).add(item);

        int[] res = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : buckets.get(grp)) res[idx++] = item;
        }
        return res;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] in) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < in.length; i++) if (in[i] == 0) q.offer(i);
        while (!q.isEmpty()) {
            int curr = q.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                if (--in[next] == 0) q.offer(next);
            }
        }
        return order.size() == graph.size() ? order : new ArrayList<>();
    }
}