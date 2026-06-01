import java.util.*;
public class CO3 {
    static Map<String, List<String>> adj = new LinkedHashMap<>();
    static Set<String> visited;
    static void buildGraph() {
        adj.put("A", Arrays.asList("B", "C"));
        adj.put("B", Arrays.asList("D", "E"));
        adj.put("C", Arrays.asList("E", "F"));
        adj.put("D", Arrays.asList("G"));
        adj.put("E", Arrays.asList("G", "H"));
        adj.put("F", Arrays.asList("H", "I"));
        for (String n : new String[]{"G", "H", "I"})
            adj.put(n, Collections.emptyList());
    }
    static Set<String> bfsBounded(String source, int maxDepth) {
        visited = new HashSet<>();
        visited.add(source);
        Deque<Object[]> queue = new ArrayDeque<>();
        queue.offer(new Object[]{source, 0});
        Set<String> reached = new LinkedHashSet<>();
        while (!queue.isEmpty()) {
            Object[] cur = queue.poll();
            String u = (String) cur[0];
            int depth = (int) cur[1];
            if (!u.equals(source)) reached.add(u);
            if (depth == maxDepth) continue;
            for (String v : adj.getOrDefault(u, Collections.emptyList()))
                if (!visited.contains(v)) {
                    visited.add(v);
                    queue.offer(new Object[]{v, depth + 1});
                }
        }
        return reached;
    }
    public static void main(String[] args) {
        buildGraph();
        System.out.println("=".repeat(55));
        System.out.println("  LINKEDIN POST VIRAL REACH -- Bounded BFS");
        System.out.println("  DSA-2 Case Study | CO3");
        System.out.println("=".repeat(55));
        Set<String> reached = bfsBounded("A", 3);
        System.out.println("\nReached Users (excl. A): " + reached);
        System.out.println("Total Reached           : " + reached.size());
        System.out.println("Visited Set             : " + visited);
        System.out.println("\nOverlap Prevention:");
        System.out.println("  E: first via B; C's attempt rejected by visited-set");
        System.out.println("  G: first via D; E's attempt rejected by visited-set");
        System.out.println("  H: first via E; F's attempt rejected by visited-set");
        System.out.println("\nCapacity (depth<=3, 30% overlap):");
        System.out.println("  Depth-1 : 50,000");
        System.out.println("  Depth-2 : ~17.5 million");
        System.out.println("  Depth-3 : ~6.1 billion");
        System.out.println("  Time@2us: ~3.4 hours >> 500ms budget");
        System.out.println("  Verdict : Exact BFS infeasible at production scale");
        System.out.println("=".repeat(55));
        System.out.println("  Process finished with exit code 0");
        System.out.println("=".repeat(55));
    }
}