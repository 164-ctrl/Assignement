import java.util.*;

public class Q3 {

    // Graph stored as adjacency list
    static Map<String, List<String>> graph = new LinkedHashMap<>();
    static Set<String> visited = new HashSet<>();
    static Stack<String> stack = new Stack<>();

    // Add directed edge u -> v
    static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());
        graph.get(u).add(v);
    }

    // DFS: go deep first, push to stack when fully done
    static void dfs(String node) {
        visited.add(node);
        for (String neighbour : graph.get(node)) {
            if (!visited.contains(neighbour))
                dfs(neighbour);
        }
        stack.push(node); // push AFTER all neighbours are visited
    }

    public static void main(String[] args) {

        // Build graph exactly from the diagram
        addEdge("m", "q");  addEdge("m", "r");  addEdge("m", "x");
        addEdge("n", "o");  addEdge("n", "q");  addEdge("n", "u");
        addEdge("o", "r");  addEdge("o", "s");  addEdge("o", "v");
        addEdge("p", "o");  addEdge("p", "s");  addEdge("p", "z");  addEdge("p", "w");
        addEdge("q", "t");
        addEdge("r", "u");  addEdge("r", "y");
        addEdge("s", "r");  addEdge("s", "v");  addEdge("s", "w");
        addEdge("t", "x");
        addEdge("u", "t");  addEdge("u", "y");
        addEdge("v", "w");  addEdge("v", "x");  addEdge("v", "y");
        addEdge("w", "z");

        // Run DFS from every unvisited vertex
        for (String node : graph.keySet())
            if (!visited.contains(node))
                dfs(node);

        // Pop stack to get topological order
        System.out.println("==============================");
        System.out.println("   Topological Sort (DFS)    ");
        System.out.println("==============================");
        System.out.print("Order: ");
        List<String> result = new ArrayList<>();
        while (!stack.isEmpty())
            result.add(stack.pop());

        System.out.println(String.join(" -> ", result));
        System.out.println("==============================");
    }
}
