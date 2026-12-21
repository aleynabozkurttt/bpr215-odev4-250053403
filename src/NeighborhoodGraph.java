import java.util.*;

public class NeighborhoodGraph {
    Map<String, List<String>> adjacency = new HashMap<>();

    public void addNeighborhood(String name) {
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addRoad(String a, String b) {
        adjacency.get(a).add(b);
        adjacency.get(b).add(a);
    }

    public void removeRoad(String a, String b) {
        adjacency.get(a).remove(b);
        adjacency.get(b).remove(a);
    }
}
