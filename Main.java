import java.util.List;

class Main {
  public static void main(String[] args) {
    
    String[] vertices = {
      "Liberal Arts",               
      "Student Services",           
      "Health Careers & Sciences",  
      "Health Technologies Center", 
      "Recreation Center",          
      "Technology Learning Center", 
      "Business & Technology",      
      "Theatre"                    
    };

    
    int[][] edges = {
      {0, 1},  
      {1, 2},  
      {2, 3},  
      {1, 4},  
      {1, 6},  
      {5, 6},  
      {6, 7}   
    };

    
    UnweighedGraph<String> graph = new UnweighedGraph<>(vertices, edges);

  
    var dfs = graph.dfs(6);

   
    List<Integer> searchOrder = dfs.getSearchOrder();
    System.out.print("DFS search order: ");
    for (int v : searchOrder) {
      System.out.print(graph.getVertex(v) + " ");
    }
    System.out.println();

    
    System.out.println("Parent-child relationships:");
    for (int i = 0; i < vertices.length; i++) {
      int parent = dfs.getParent(i);
      if (parent != -1) {
        System.out.println(graph.getVertex(parent) + " is the parent of " + graph.getVertex(i));
      }
    }

  
    System.out.println("\nPaths from Business & Technology:");
    System.out.println("To Health Technologies Center:");
    dfs.printPath(3);
    System.out.println("To Student Services:");
    dfs.printPath(1);
    System.out.println("To Recreation Center:");
    dfs.printPath(4);

   
    System.out.println("\nDFS tree:");
    dfs.printTree();
  }
}
