public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 4 | Aleyna Bozkurt | 250053403");

        MinHeap<FaultTicket> heap = new MinHeap<>();
        heap.insert(new FaultTicket("Kestel", 1));

        NeighborhoodGraph graph = new NeighborhoodGraph();
        graph.addNeighborhood("Saray");
        graph.addNeighborhood("Kestel");
        graph.addRoad("Saray", "Kestel");

        System.out.println(heap.peek().neighborhood);
    }
}
