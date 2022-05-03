import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class Parser {
    private String path;
    private int noOfRows;
    private int noOfCns;
    private char[][] gBoard;

    public Parser(String path) {
        this.path = path;
        setNoOfRows();
        setNoOfCns();
        setGBoard();
    }

    private void setNoOfRows(){
        /**
         * Reads the text file, finds the number of rows.
         * Sets the value to the instance variable noOfRows.
         */
        try {
            this.noOfRows = (int) Files.lines(Path.of(path)).count();
        }catch (IOException ex){
            System.out.println(ex.toString());
        }
    }
    private void setNoOfCns(){
        /**
         * A BufferReader is used to read a line of the text file.
         * Number of characters in that line are being counted.
         * The value gets assigned to the instance variable noOfCns.
         */
        try {
            FileReader f1 = new FileReader(path);
            BufferedReader reader = new BufferedReader(f1);
            String line = reader.readLine();
            this.noOfCns = (int) line.chars().count();
        }catch (IOException ex){
            System.out.println(ex.toString());
        }
    }

    public void setGBoard(){
        /**
         * The text file is being traversed line by line.
         * The characters get stores in a 2D array of characters called gBoard.
         */
        gBoard = new char[noOfRows][noOfCns];
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            for (int i=0; i<noOfRows-1;i++) {
                String line = br.readLine();
                char [] arr = line.toCharArray();
                gBoard[i] = arr;
            }
        }catch (IOException ex){
            System.out.println(ex.toString());
        }
    }

    public int getNoOfVertices(){
        /**
         * Returns the number of characters in the text file / nodes
         */
        return (noOfRows-1)*noOfCns;
    }

    public int getNoOfRows() {
        return noOfRows;
    }

    public int getNoOfCns() {
        return noOfCns;
    }

    public char[][] getGBoard() {
        return gBoard;
    }

    public int[] startLocationFind(){
        /**
         * Loops through every single row till char 'F' is met.
         * Returns the position of the character/start character as an array.
         */
        int[] sLocation = new int[2];
        for (int n=0;n<noOfRows-1;n++) {
            for (int i = 0; i < noOfCns; i++) {
                if (gBoard[n][i] == 'S') {
                    sLocation[0] = n;
                    sLocation[1] = i;
                    break;
                }
            }
        }
        return sLocation;
    }

    public int[] endLocationFind(){
        /**
         * Loops through every single row till char 'S' is met.
         * Returns the position of the character/end character as an array.
         */
        int[] eLocation = new int[2];
        for (int n=0;n<noOfRows-1;n++) {
            for (int i = 0; i <noOfCns; i++) {
                if (gBoard[n][i] == 'F') {
                    eLocation[0] = n;
                    eLocation[1] = i;
                    break;
                }
            }
        }
        return eLocation;
    }


}
