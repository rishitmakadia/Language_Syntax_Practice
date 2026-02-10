import java.util.*;

class GraphDFS{
    int vertices;
    LinkedList<Integer> adjList[];
    GraphDFS(int v){
        this.vertices= v;
        adjList = new LinkedList[v];
        for (int i=0; i<v ;i++){
            adjList[i] = new LinkedList<>();
        }
    }

    void addEdge(int src, int dest){
        adjList[src].add(dest);
        adjList[dest].add(src);
    }

    void DFS(int start, boolean[] visited){
        visited[start]= true;
        System.out.print("  "+start);
        for (int adjNode : adjList[start]){
            if (!visited[adjNode]) {
                DFS(adjNode, visited);
            }
        }
//        System.out.println();
    }
    boolean isConnected(){
        boolean[] visited = new boolean[vertices];
        DFS(0, visited);
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                System.out.println("\nGraph is not connected. Vertex " + i + " is not reachable.");
                return false;
            }
        }
        System.out.println("\nGraph is connected.");
        return true;
    }
}

public class Graph_DFS {
    public static void main(String[] args) {
        GraphDFS g = new GraphDFS(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(3, 4);

        g.isConnected();
    }
}
