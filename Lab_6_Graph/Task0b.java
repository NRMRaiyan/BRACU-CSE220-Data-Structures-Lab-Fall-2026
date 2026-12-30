// EdgeNode.java
class EdgeNode {
    int dest;
    EdgeNode next;

    public EdgeNode(int dest) {
        this.dest = dest;
        this.next = null;
    }
}

// GrpahDemo.java
public class Task0b {
    public static void main(String[] args) {
        int V = 7; // number of vertices
        EdgeNode[] adjList = new EdgeNode[V]; // array of adjacency lists

        // Add edges (undirected)
        GraphUtils.addEdge(adjList, 0, 1);
        GraphUtils.addEdge(adjList, 0, 6);
        GraphUtils.addEdge(adjList, 0, 5);
        GraphUtils.addEdge(adjList, 1, 0);
        GraphUtils.addEdge(adjList, 1, 2);
        GraphUtils.addEdge(adjList, 1, 6);
        GraphUtils.addEdge(adjList, 2, 1);
        GraphUtils.addEdge(adjList, 2, 3);
        GraphUtils.addEdge(adjList, 2, 5);
        GraphUtils.addEdge(adjList, 3, 2);
        GraphUtils.addEdge(adjList, 3, 4);
        GraphUtils.addEdge(adjList, 3, 5);
        GraphUtils.addEdge(adjList, 4, 2);
        GraphUtils.addEdge(adjList, 4, 3);
        GraphUtils.addEdge(adjList, 4, 5);
        GraphUtils.addEdge(adjList, 5, 2);
        GraphUtils.addEdge(adjList, 5, 3);
        GraphUtils.addEdge(adjList, 5, 4);
        GraphUtils.addEdge(adjList, 6, 1);
        GraphUtils.addEdge(adjList, 6, 5);
        GraphUtils.addEdge(adjList, 6, 0);

        // Show adjacency list
        System.out.println("Adjacency List Representation:");
        GraphUtils.showAdjList(adjList);

        System.out.println("Max Degree : " + GraphUtils.maxDegree(adjList));
    }

}
