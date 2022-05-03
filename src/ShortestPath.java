
/**
 * Student Name : Yapa Jayasinghe
 * Student ID   : 20200137
 * Note         : For this CW a Self Certification was made
 */

import java.util.List;

public class ShortestPath {
    public static void main(String[] args) {

        Find find = new Find("SampleFiles/set2/puzzle_2560.txt");
        List<String> path = find.getShortPath();

        //if the path list is not empty the list elements are being printed.
        //while iterating through the list.
        if (path != null && path.size() > 0) {
            System.out.println("The shortest path is,");
            for (int i=0;i< path.size();i++){
                System.out.println(path.get(i));
            }
            System.out.println("Done!");
        } else {
            System.out.println("Destination is not found");
        }

    }
}
