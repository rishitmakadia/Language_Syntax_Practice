import java.util.*;

class GraphBFS{
    int vertices;
    LinkedList<Integer>[] adjList;
    GraphBFS(int v){
        this.vertices= v;
        adjList = new LinkedList[v];
        for(int i=0; i<v; i++){
            adjList[i] = new LinkedList<>();
        }
    }
    void addEdge(int src, int dest){
        adjList[src].add(dest);
        adjList[dest].add(src);
    }
    void bfs(int start){
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        visited[start]=true;
        queue.add(start);
        while(!queue.isEmpty()){
            int curr = queue.poll();
            System.out.print(curr + " ");
            for (int adjNode : adjList[curr]){  //for (int i = 0; i < adjList[node].length; i++)
                if(!visited[adjNode]){
                    visited[adjNode]= true;
                    queue.add(adjNode);
                }
            }
        }
        System.out.println();
    }
}

public class Graph_BFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GraphBFS g = new GraphBFS(6);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 5);

        g.bfs(0);
    }
}
