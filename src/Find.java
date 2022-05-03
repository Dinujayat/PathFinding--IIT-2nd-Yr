import java.util.*;

public class Find {
    private final Parser p ;
    private List<String> shortPath;

    // All possible movements from one index position.
    private static final int[] row = { -1, 0, 0, 1 };
    private static final int[] col = { 0, -1, 1, 0 };

    public Find(String path){
        /**
         * path - path to the text file from content root.
         * In the process of initializing an object,
         * a parser object gets created
         * and the find path method gets executed
         */
        this.p = new Parser(path);
        findPath();
    }

    private boolean isValid(int x, int y, int Nx, int Ny) {
        /**
         * x - row number y - column number.
         * Nx - number of rows Ny - number of columns.
         * if the relevant index position is accessible, method returns true.
         */
        boolean val = false;
        if ((x >= 0 && x <Nx)&&(y >= 0 && y < Ny)&&(p.getGBoard()[x][y]!='0')){
            val =  true;
        }
        return val;
    }



    private void findPath(Node node, List<String> path) {
        /**
         * method to find path from source to destination.
         */
        if (node != null) {
            findPath(node.parent, path);
            path.add(node.getMovement());
        }
    }

    private void findPath() {
        /**
         * Finds the shortest path in the 2D array
         * from the starting index position to the ending index position.
         * */
        // list to store shortest path.
        List<String> path = new ArrayList<>();

        // getting the start and end location from the parser.
        int [] sLocation = p.startLocationFind();
        int [] eLocation = p.endLocationFind();

        // checks if the 2D array is empty or not.
        if (p.getNoOfVertices() == 0) {
            shortPath =  path;
        }

        // Nx and Ny represent the number of rows and number of columns.
        int Nx = p.getNoOfRows();
        int Ny = p.getNoOfCns();

        // creating a queue and enqueueing the first node
        Queue<Node> q = new ArrayDeque<>();
        Node src = new Node(sLocation[0], sLocation[1], null);
        q.add(src);

        // initializing a set to check if the 2D array index is visited.
        Set<String> visited = new HashSet<>();
        String key = src.x + "," + src.y;
        visited.add(key);

        // until the queue is empty a while loop is being executed.
        while (!q.isEmpty())
        {
            // dequeue front node.
            Node curr = q.poll();
            int i = curr.x;
            int j = curr.y;

            // return if the destination is found
            if (i == eLocation[0] && j == eLocation[1]) {
                findPath(curr, path);
                shortPath = path;
            }

            // checking all four possible movements from the current index position
            // and recur for each valid movement
            for (int k = 0; k < row.length; k++) {
                // getting next position coordinates using the value of the current index position.
                int x = i + row[k] ;
                int y = j + col[k] ;

                // checking if it is possible to go to the next position.
                // from the current position.
                if (isValid(x, y, Nx, Ny)) {
                    // constructing the next cell node
                    Node next = new Node(x, y, curr);
                    key = next.x + "," + next.y;
                    // if it isn't visited yet
                    if (!visited.contains(key)) {
                        // enqueued and marked as visited.
                        q.add(next);
                        visited.add(key);
                    }
                }
            }
        }

        // if the path is not possible
        shortPath =  path;
    }

    public List<String> getShortPath() {
        /**
         * Returns a collection of String values of the index positions of the path.
         */
        return shortPath;
    }

}
