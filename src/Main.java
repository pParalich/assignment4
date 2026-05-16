public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        graph.addEdge("Almaty", "Astana", 2.0);
        graph.addEdge("Almaty", "Shymkent", 5.0);
        graph.addEdge("Astana", "Kostanay", 3.0);
        graph.addEdge("Shymkent", "Kostanay", 1.0);

        System.out.println("--- BFS Test from Almaty ---");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");
        Vertex<String> destinationBfs = graph.getVertex("Kostanay");
        if (bfs.hasPathTo(destinationBfs)) {
            System.out.println("Path (BFS): " + bfs.pathTo(destinationBfs));
        }

        System.out.println("\n--- Dijkstra Test from Almaty ---");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");
        Vertex<String> destinationDijkstra = graph.getVertex("Kostanay");
        if (dijkstra.hasPathTo(destinationDijkstra)) {
            System.out.println("Shortest path (Dijkstra): " + dijkstra.pathTo(destinationDijkstra));
            System.out.println("Path length: " + dijkstra.getDistanceTo("Kostanay"));
        }
    }
}