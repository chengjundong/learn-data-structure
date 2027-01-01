package jd.cheng.graph;

import java.util.*;

/**
 * @author jared
 * @since 2026/12/31
 */
public class Dijkstra {

    private record Edge(int source, int destination, int weight) {

    }

    private record DistanceToVertex(int id, int distance) {

    }

    private Edge toEdge(int[] edge) {
        return new Edge(edge[0], edge[1], edge[2]);
    }

    /**
     * Array without optimization, edges are scanned repeatedly
     *
     * @param n      -- total vertex count
     * @param edges  -- edges ([ui, vi, wi] -- source, destination, weight)
     * @param source -- source vertex, numbered from 0 to n - 1
     * @return the shortest distance from {@code source}
     */
    public int[] findTheShortestPathV1(int n, int[][] edges, int source) {
        // the shortest path from source to vertex V
        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);
        // true -- the shortest path from source to V is settled
        // that vertex V can be used for next shortest path discover
        boolean[] settled = new boolean[n];
        // init source, as it is numbered from 0 to n - 1, no array-out-of-bound concern
        distance[source] = 0;
        settled[source] = true;

        // create an adjacency list
        Map<Integer, List<Edge>> spareAdjacencyList = new HashMap<>();
        for (int[] edge : edges) {
            Edge e = this.toEdge(edge);
            if (spareAdjacencyList.containsKey(e.source)) {
                spareAdjacencyList.get(e.source).add(e);
            } else {
                List<Edge> es = new ArrayList<>();
                es.add(e);
                spareAdjacencyList.put(e.source, es);
            }
        }

        // calculate the shorten path
        int lastSettledVertex = source;
        PriorityQueue<DistanceToVertex> pq = new PriorityQueue<>(Comparator.comparing(DistanceToVertex::distance));
        while (true) {
            // relaxation by last settled vertex
            this.relaxation(lastSettledVertex, spareAdjacencyList, distance, settled, pq);

            // find the next vertex to settle, reaching to it costs next to reaching to the last settled vertex
            int nextVertexToSettle = this.selectCurrentVertexToSettle(pq, settled);

            // no new vertex can be reached
            if (nextVertexToSettle == -1) {
                break;
            }

            // each time, same one vertex which is taken the shortest path to reach
            settled[nextVertexToSettle] = true;
            lastSettledVertex = nextVertexToSettle;
        }


        return distance;
    }

    private void relaxation(int vertex, Map<Integer, List<Edge>> spareAdjacencyList,
                            int[] distance, boolean[] settled, PriorityQueue<DistanceToVertex> pq) {
        List<Edge> es = spareAdjacencyList.getOrDefault(vertex, List.of());
        for (Edge e : es) {
            if (!settled[e.destination]) {
                distance[e.destination] = Math.min(distance[e.destination], distance[e.source] + e.weight);
                pq.offer(new DistanceToVertex(e.destination, distance[e.destination]));
            }
        }
    }

    private int selectCurrentVertexToSettle(PriorityQueue<DistanceToVertex> pq, boolean[] settled) {
        while (!pq.isEmpty()) {
            DistanceToVertex dtv = pq.poll();
            // poll the distance from priority queue
            // because of relaxation, each the unsettled vertex must have its shortest path been polled at first
            // if any settled vertex's distance is less than the unsettled one and gets polled from queue, just ignore it
            if (!settled[dtv.id]) {
                return dtv.id;
            }
        }

        return -1;
    }
}
