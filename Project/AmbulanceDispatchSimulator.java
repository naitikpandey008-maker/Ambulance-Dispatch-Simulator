
import java.util.*;

public class AmbulanceDispatchSimulator {

    // Locations: 0=Hospital, 1=Sector1, 2=Sector2, 3=Sector3
    static String[] places = {
        "Hospital", "Sector1", "Sector2", "Sector3"
    };

    // Weighted graph (adjacency matrix)
    static int[][] graph = new int[4][4];

    static class Ambulance {
        String id, location;
        boolean available = true;

        Ambulance(String id, String location) {
            this.id = id;
            this.location = location;
        }
    }

    static class Request {
        String location;
        int severity, order;

        Request(String location, int severity, int order) {
            this.location = location;
            this.severity = severity;
            this.order = order;
        }
    }

    static class PathResult {
        int distance;
        String path;

        PathResult(int distance, String path) {
            this.distance = distance;
            this.path = path;
        }
    }

    static Ambulance[] ambulances;
    static PriorityQueue<Request> queue =
        new PriorityQueue<>(
            Comparator.comparingInt((Request r) -> r.severity)
                      .thenComparingInt(r -> r.order)
        );

    static int order = 0;

    // Create city map
    static void createMap() {
        addRoad(0, 1, 4);
        addRoad(1, 2, 3);
        addRoad(2, 3, 5);
        addRoad(0, 3, 10);
    }

    static void addRoad(int a, int b, int distance) {
        graph[a][b] = distance;
        graph[b][a] = distance;
    }

    // Reset ambulances
    static void reset() {
        ambulances = new Ambulance[] {
            new Ambulance("AMB1", "Hospital"),
            new Ambulance("AMB2", "Sector3")
        };

        queue.clear();
        order = 0;
    }

    // Find location number
    static int getLocation(String location) {
        for (int i = 0; i < places.length; i++) {
            if (places[i].equalsIgnoreCase(location))
                return i;
        }
        return -1;
    }

    // Dijkstra's shortest path algorithm
    static PathResult dijkstra(String source, String destination) {
        int start = getLocation(source);
        int end = getLocation(destination);

        int[] dist = {99999, 99999, 99999, 99999};
        int[] parent = {-1, -1, -1, -1};
        boolean[] visited = new boolean[4];

        dist[start] = 0;

        for (int i = 0; i < 4; i++) {
            int u = -1;

            for (int j = 0; j < 4; j++) {
                if (!visited[j] &&
                    (u == -1 || dist[j] < dist[u])) {
                    u = j;
                }
            }

            if (u == -1 || dist[u] == 99999) break;

            visited[u] = true;

            for (int v = 0; v < 4; v++) {
                if (graph[u][v] > 0 &&
                    dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        String path = "";
        for (int v = end; v != -1; v = parent[v]) {
            path = places[v] + (path.isEmpty() ? "" : " -> " + path);
        }

        return new PathResult(dist[end], path);
    }

    // Find nearest available ambulance
    static Ambulance nearest(String location) {
        Ambulance best = null;
        int min = 99999;

        for (Ambulance a : ambulances) {
            if (a.available) {
                int d = dijkstra(a.location, location).distance;

                if (d < min) {
                    min = d;
                    best = a;
                }
            }
        }
        return best;
    }

    // Dispatch ambulance
    static void dispatch(Ambulance a, String location) {
        PathResult p = dijkstra(a.location, location);

        a.available = false;
        a.location = location;

        System.out.println(a.id + " dispatched.");
        System.out.println("Path: " + p.path);
        System.out.println("Distance: " + p.distance + " km");
        System.out.println(a.id + " status: Busy");
    }

    // Receive emergency request
    static void emergency(String location, int severity) {
        System.out.println("Emergency at: " + location +
                           ", Severity " + severity);

        if (getLocation(location) == -1) {
            System.out.println("Location " + location + " not found.");
            return;
        }

        if (severity < 1 || severity > 3) {
            System.out.println("Invalid severity.");
            return;
        }

        Ambulance a = nearest(location);

        if (a == null) {
            queue.offer(new Request(location, severity, order++));
            System.out.println("No ambulance available. Request queued.");
        } else {
            System.out.println("Nearest ambulance: " + a.id);
            dispatch(a, location);
        }
    }

    // Complete trip and serve waiting requests
    static void completeTrip(String id) {
        for (Ambulance a : ambulances) {
            if (a.id.equals(id) && !a.available) {
                a.available = true;

                System.out.println("\n" + id + " is free.");

                if (!queue.isEmpty()) {
                    Request r = queue.poll();

                    System.out.println(
                        "Serving most severe request: " +
                        r.location + " (Severity " + r.severity + ")"
                    );

                    Ambulance next = nearest(r.location);
                    dispatch(next, r.location);
                }
                return;
            }
        }
    }

    // Display all test cases
    public static void main(String[] args) {

        createMap();

        // TEST CASE 1
        System.out.println("\n===== TEST CASE 1 =====");
        reset();
        emergency("Sector2", 2);

        // TEST CASE 2
        System.out.println("\n===== TEST CASE 2 =====");
        reset();
        emergency("Hospital", 1);

        // TEST CASE 3
        System.out.println("\n===== TEST CASE 3 =====");
        emergency("Sector9", 1);

        // TEST CASE 4
        System.out.println("\n===== TEST CASE 4 =====");
        reset();

        // AMB2 becomes busy, as in Test Case 1
        emergencySetup();

        emergency("Sector3", 3); // (a)
        emergency("Sector1", 2); // (b)
        emergency("Sector2", 1); // (c)

        completeTrip("AMB1");    // (d)
    }

    // Prepare the state for Test Case 4
    static void emergencySetup() {
        Ambulance a = nearest("Sector2");
        a.available = false;
        a.location = "Sector2";
    }
}
