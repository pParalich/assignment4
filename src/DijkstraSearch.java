import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo = new HashMap<>();
    private PriorityQueue<VertexNode<V>> pq = new PriorityQueue<>(Comparator.comparingDouble(VertexNode::getDistance));

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(graph.getVertex(sourceData));
        if (this.source == null) return;

        for (Vertex<V> v : graph.getVertices().values()) {
            distTo.put(v, Double.POSITIVE_INFINITY);
        }
        distTo.put(source, 0.0);

        pq.add(new VertexNode<>(source, 0.0));
        while (!pq.isEmpty()) {
            VertexNode<V> node = pq.poll();
            Vertex<V> v = node.getVertex();

            if (node.getDistance() > distTo.get(v)) continue;

            relax(v);
        }
    }

    private void relax(Vertex<V> v) {
        for (Map.Entry<Vertex<V>, Double> entry : v.getAdjacentVertices().entrySet()) {
            Vertex<V> w = entry.getKey();
            double weight = entry.getValue();

            if (distTo.get(w) > distTo.get(v) + weight) {
                distTo.put(w, distTo.get(v) + weight);
                edgeTo.put(w, v);
                marked.add(w);
                pq.add(new VertexNode<>(w, distTo.get(w)));
            }
        }
    }

    public double getDistanceTo(V destData) {

        for (Map.Entry<Vertex<V>, Double> entry : distTo.entrySet()) {
            if (entry.getKey().getData().equals(destData)) {
                return entry.getValue();
            }
        }
        return Double.POSITIVE_INFINITY;
    }

    private static class VertexNode<V> {
        private final Vertex<V> vertex;
        private final double distance;

        public VertexNode(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        public Vertex<V> getVertex() { return vertex; }
        public double getDistance() { return distance; }
    }
}