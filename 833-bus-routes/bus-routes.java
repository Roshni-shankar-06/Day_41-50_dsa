import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        // Map each bus stop to the list of route indices passing through it
        Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();
        for (int routeIdx = 0; routeIdx < routes.length; routeIdx++) {
            for (int stop : routes[routeIdx]) {
                stopToRoutes.computeIfAbsent(stop, k -> new ArrayList<>()).add(routeIdx);
            }
        }

        if (!stopToRoutes.containsKey(source) || !stopToRoutes.containsKey(target)) {
            return -1;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visitedRoute = new boolean[routes.length];
        Set<Integer> visitedStop = new HashSet<>();

        // Start BFS from all routes accessible at the source stop
        for (int routeIdx : stopToRoutes.get(source)) {
            queue.offer(routeIdx);
            visitedRoute[routeIdx] = true;
        }
        visitedStop.add(source);

        int buses = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int currRoute = queue.poll();

                for (int stop : routes[currRoute]) {
                    if (stop == target) {
                        return buses;
                    }
                    if (visitedStop.add(stop)) {
                        for (int nextRoute : stopToRoutes.get(stop)) {
                            if (!visitedRoute[nextRoute]) {
                                visitedRoute[nextRoute] = true;
                                queue.offer(nextRoute);
                            }
                        }
                    }
                }
            }
            buses++;
        }

        return -1;
    }
}
