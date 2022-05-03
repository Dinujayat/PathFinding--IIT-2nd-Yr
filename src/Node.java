public class Node {
    // x and y -> index positions of the 2D array.
    int x;
    int y;
    // A reference to the parent node.
    Node parent;

    Node(int x, int y, Node parent) {
        this.x = x;
        this.y = y;
        this.parent = parent;
    }

    public String getMovement() {
        /**
         * Returns the nature of the move made.
         */
        String movement;
        if(parent!=null && parent.x == this.x && parent.y< this.y){
            movement = "Move Right to ("+x+","+ y +')';
        }else if (parent!=null && parent.x == this.x && parent.y> this.y){
            movement = "Move Left to ("+x+","+ y+')';
        }else if(parent!=null && parent.x<this.x){
            movement = "Move down to ("+x+","+y+')';
        }else if(parent!=null && parent.x>this.x){
            movement = "Move up to ("+x+","+y+')';
        }else {
            movement = "Start at ("+x+","+y+')';
        }
        return movement;
    }
}
