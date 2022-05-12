# PathFinding--IIT-2nd-Yr

## This is the 2nd year Algo CW !!

### Choice of data structure and algorithm.<br>
Out of the path finding algorithms, BFS (Breadth First Search), DFS (Depth First Search), 
Dijkstra and A*, the author has chosen BFS as the solution along with a 2D array as the data 
structure to represent an implicit graph (not an actual graph, the 2D array and its index 
positions can be used to represents a graph).<br>

### Reasons,

(For choosing the data structure)<br>

The initial approach had been to map the whole text file to a graph represented by an
adjacency list (a list of LinkedList’s) with the character positions as nodes and relevant
possible paths as edges but taking into consideration the execution time of the program it was 
not a feasible approach.
Hence the use of a 2D array to represent a graph implicitly. Since it reduces the overall 
execution time.<br><br>

(For choosing BFS)<br>

Out of the 4 main path finding algorithms the Dijkstra and A* algorithms could not be used 
since there is no weight component to the problem (these 2 algorithms are implemented on 
weighted graphs).<br>

The author chose BFS over DFS for reasons such as,<br>

  • BFS is not based on the concept of backtracking, but DFS is based on this (traverses through all the possible paths). Therefore, the time complexity of using BFS is relatively lower when compared with DFS.<br>
  • In BFS siblings are visited first while in DFS children are being visited before 
    siblings.<br>
  • BFS uses the queue data structure while DFS uses the stack data structure and BFS in general is used to find the single source shortest path in an unweighted graph. SinceBFS reaches nodes with the minimum number of edges from a source node<br>
