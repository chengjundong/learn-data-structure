package jd.cheng.graph;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class DijkstraTest {

    private final Dijkstra d = new Dijkstra();


    private static final int INF = Integer.MAX_VALUE;

    @ParameterizedTest(name = "{0}")
    @MethodSource("data")
    void test(String name, int n, int[][] edges,
              int source, int[] expected) {

        assertArrayEquals(expected, d.findTheShortestPathV1(n, edges, source));
    }

    static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of(
                        "Single vertex",
                        1,
                        new int[][]{},
                        0,
                        new int[]{0}
                ),

                Arguments.of(
                        "Single edge",
                        2,
                        new int[][]{
                                {0, 1, 5}
                        },
                        0,
                        new int[]{0, 5}
                ),

                Arguments.of(
                        "Linear graph",
                        4,
                        new int[][]{
                                {0, 1, 2},
                                {1, 2, 3},
                                {2, 3, 4}
                        },
                        0,
                        new int[]{0, 2, 5, 9}
                ),

                Arguments.of(
                        "Star graph",
                        4,
                        new int[][]{
                                {0, 1, 2},
                                {0, 2, 5},
                                {0, 3, 3}
                        },
                        0,
                        new int[]{0, 2, 5, 3}
                ),

                Arguments.of(
                        "Multiple paths",
                        3,
                        new int[][]{
                                {0, 1, 10},
                                {0, 2, 1},
                                {2, 1, 2}
                        },
                        0,
                        new int[]{0, 3, 1}
                ),

                Arguments.of(
                        "Disconnected graph",
                        4,
                        new int[][]{
                                {0, 1, 2},
                                {2, 3, 3}
                        },
                        0,
                        new int[]{0, 2, INF, INF}
                ),

                Arguments.of(
                        "Directed cycle",
                        3,
                        new int[][]{
                                {0, 1, 2},
                                {1, 2, 3},
                                {2, 0, 4}
                        },
                        0,
                        new int[]{0, 2, 5}
                ),

                Arguments.of(
                        "Equal-cost paths",
                        4,
                        new int[][]{
                                {0, 1, 2},
                                {0, 2, 2},
                                {1, 3, 3},
                                {2, 3, 3}
                        },
                        0,
                        new int[]{0, 2, 2, 5}
                ),

                Arguments.of(
                        "Zero-weight edges",
                        4,
                        new int[][]{
                                {0, 1, 0},
                                {1, 2, 0},
                                {2, 3, 5}
                        },
                        0,
                        new int[]{0, 0, 0, 5}
                ),

                Arguments.of(
                        "Zero-weight cycle",
                        3,
                        new int[][]{
                                {0, 1, 0},
                                {1, 0, 0},
                                {1, 2, 5}
                        },
                        0,
                        new int[]{0, 0, 5}
                ),

                Arguments.of(
                        "Non-zero source",
                        4,
                        new int[][]{
                                {3, 2, 1},
                                {2, 1, 2},
                                {1, 0, 3}
                        },
                        3,
                        new int[]{6, 3, 1, 0}
                ),

                Arguments.of(
                        "Isolated source",
                        3,
                        new int[][]{
                                {1, 2, 5}
                        },
                        0,
                        new int[]{0, INF, INF}
                ),

                Arguments.of(
                        "Parallel edges",
                        3,
                        new int[][]{
                                {0, 1, 10},
                                {0, 1, 2},
                                {1, 2, 3}
                        },
                        0,
                        new int[]{0, 2, 5}
                ),

                Arguments.of(
                        "Unsorted edges",
                        5,
                        new int[][]{
                                {3, 4, 4},
                                {2, 3, 3},
                                {1, 2, 2},
                                {0, 1, 1}
                        },
                        0,
                        new int[]{0, 1, 3, 6, 10}
                ),

                Arguments.of(
                        "Premature termination",
                        4,
                        new int[][]{
                                {0, 1, 1},
                                {0, 2, 2},
                                {2, 3, 3}
                        },
                        0,
                        new int[]{0, 1, 2, 5}
                ),

                Arguments.of(
                        "Complex graph",
                        6,
                        new int[][]{
                                {0, 1, 7},
                                {0, 2, 9},
                                {0, 5, 14},
                                {1, 2, 10},
                                {1, 3, 15},
                                {2, 3, 11},
                                {2, 5, 2},
                                {5, 4, 9},
                                {3, 4, 6}
                        },
                        0,
                        new int[]{0, 7, 9, 20, 20, 11}
                )
        );
    }
}
