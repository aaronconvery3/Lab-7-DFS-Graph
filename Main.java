import java.util.List;

class Main {
  public static void main(String[] args) {
    // 1. Define the vertices based on your specific numbering
        String[] vertices = {
            "Liberal Arts",                  // 0
            "Student Services",              // 1
            "Health Careers & Sciences",     // 2
            "Health Technologies Center",    // 3
            "Recreation Center",             // 4
            "Technology Learning Center",    // 5
            "Business & Technology",         // 6
            "Theatre"                        // 7
        };

        // 2. Define Edges based on the walkways in the campus map
        // Format: {source, destination}
        int[][] edges = {
            {0, 1}, {0, 7}, {1, 0},          // Liberal Arts connections
            {1, 2}, {1, 5}, {1, 6},          // Student Services connections
            {2, 1}, {2, 3},                  // Health Careers connections
            {3, 2}, {3, 4},                  // Health Tech connections
            {4, 3}, {4, 5},                  // Recreation Center connections
            {5, 1}, {5, 4}, {5, 6},          // Tech Learning Center connections
            {6, 1}, {6, 5}, {6, 7},          // Business & Tech connections
            {7, 0}, {7, 6}                   // Theatre connections
        };

        // 3. Create the graph using the vertices and edges
        UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);

        // 4. Perform DFS starting from "Business & Technology" (Vertex 6)
        UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

        // 5. Retrieve and print the search order of the DFS traversal
        List<Integer> searchOrder = dfs.getSearchOrder();
        System.out.println("DFS Search Order starting from Business & Technology:");
        for (int i = 0; i < searchOrder.size(); i++) {
            System.out.print(graph.getVertex(searchOrder.get(i)) + (i < searchOrder.size() - 1 ? " -> " : ""));
        }
        System.out.println("\n");

        // 6. Print parent-child relationships for each vertex
        System.out.println("Parent-Child Relationships (DFS Tree):");
        dfs.printTree();
        System.out.println();

        // 7. Call printPath() for specific destinations
        System.out.println("Path to Health Technologies Center:");
        dfs.printPath(3);
        
        System.out.println("\nPath to Student Services:");
        dfs.printPath(1);
        
        System.out.println("\nPath to Recreation Center:");
        dfs.printPath(4);
        System.out.println();

        // 8. Call printTree() to print the entire DFS tree structure
        System.out.println("Full DFS Tree Structure:");
        dfs.printTree();
    }
}