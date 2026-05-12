import java.util.ArrayList;

public class Q1 {

    public static void main(String[] args) {

        int V = 4; // 4 vertices: 0, 1, 2, 3


        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();

        // Create an empty list for each vertex
        for (int i = 0; i < V; i++)
            adjList.add(new ArrayList<>());

        // Connect every vertex to every other vertex
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                if (i != j)
                    adjList.get(i).add(j);

        System.out.println("===> Adjacency List <===");
        for (int i = 0; i < V; i++)
            System.out.println("Vertex " + i + " --> " + adjList.get(i));


        int[][] adjMatrix = new int[V][V];

        // Set 1 where edge exists (skip diagonal – no self loops)
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                if (i != j)
                    adjMatrix[i][j] = 1;

        System.out.println("\n===> Adjacency Matrix <===");
        System.out.println("     V0  V1  V2  V3");
        for (int i = 0; i < V; i++) {
            System.out.print("  V" + i + " ");
            for (int j = 0; j < V; j++)
                System.out.printf("%4d", adjMatrix[i][j]);
            System.out.println();
        }
    }
}