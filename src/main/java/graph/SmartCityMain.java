package graph;

import graph.util.*;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;
import java.util.*;

public class SmartCityMain {
    public static void main(String[] args) throws Exception {
        System.out.println("=== SMART CITY SCHEDULING ===");
        Graph g = JsonLoader.load("src/main/resources/data/graph_1.json");
        System.out.println("Graph loaded with " + g.size() + " nodes");

        long t1 = Metrics.time(() -> {
            TarjanSCC scc = new TarjanSCC(g);
            System.out.println("SCCs: " + scc.getSCCs().size());
        });

        Graph dag = Condensation.buildCondensation(g);
        List<Integer> topo = TopologicalSort.sort(dag);
        int[] dist = DagShortestPaths.shortestPath(dag, 0);

        System.out.println("Topo order: " + topo);
        System.out.println("Shortest distances from 0: " + Arrays.toString(dist));
        System.out.println("Total time: " + t1 + " ms");
    }
}
