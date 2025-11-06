package graph;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class DatasetGenerator {

    public static void main(String[] args) throws IOException {
        generateAll();
    }

    public static void generateAll() throws IOException {
        int[][] sizes = {{8, 12}, {15, 30}, {40, 120}};
        String[] names = {"small", "medium", "large"};

        for (int i = 0; i < sizes.length; i++) {
            String path = "src/main/resources/data/" + names[i] + "_graph.json";
            generateGraph(sizes[i][0], sizes[i][1], path);
            System.out.println("Created dataset: " + path);
        }
    }

    private static void generateGraph(int n, int m, String path) throws IOException {
        Random rand = new Random();
        JSONArray edges = new JSONArray();

        for (int i = 0; i < m; i++) {
            int u = rand.nextInt(n);
            int v = rand.nextInt(n);
            if (u == v) continue;
            int w = rand.nextInt(20) + 1;

            JSONObject e = new JSONObject();
            e.put("u", u);
            e.put("v", v);
            e.put("w", w);
            edges.put(e);
        }

        JSONObject obj = new JSONObject();
        obj.put("directed", true);
        obj.put("n", n);
        obj.put("edges", edges);
        obj.put("weight_model", "edge");

        Files.createDirectories(Path.of("src/main/resources/data"));
        Files.writeString(Path.of(path), obj.toString(2));
    }
}
