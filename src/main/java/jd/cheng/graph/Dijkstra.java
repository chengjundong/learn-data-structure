package jd.cheng.graph;

import java.util.Arrays;

/**
 * @author jared
 * @since 2026/12/31
 */
public class Dijkstra {

    /**
     * Array without optimization, edges are scanned repeatedly
     *
     * @param n -- total vertex count
     * @param edges -- edges ([ui, vi, wi] -- source, destination, weight)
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

        while(true) {
            int currMinDistance = Integer.MAX_VALUE;
            int currVertex = -1;
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (settled[u] && !settled[v]) {
                    distance[v] = Math.min(distance[v], distance[u] + w);
                    if (distance[v] < currMinDistance) {
                        currMinDistance = distance[v];
                        currVertex = v;
                    }
                }
            }

            // no new vertex can be reached
            if (currVertex == -1) {
                break;
            }

            // each time, same one vertex which is taken the shortest path to reach
            settled[currVertex] = true;
        }


        return distance;
    }
}
