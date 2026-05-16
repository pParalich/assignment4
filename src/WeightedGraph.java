import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices = new HashMap<>();

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public void addEdge(V sourceData, V destData, double weight) {
        addVertex(sourceData);
        addVertex(destData);

        Vertex<V> source = getVertex(sourceData);
        Vertex<V> dest = getVertex(destData);

        source.addAdjacentVertex(dest, weight);
    }

    public Map<V, Vertex<V>> getVertices() {
        return vertices;
    }
}