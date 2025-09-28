//David Sierra
package mazeSolver;
import java.util.ArrayList;
public class MazeSolver {
    private final char OPEN = '.';
    private final char BLOCKED = '#';
    private final char START = 'S';
    private final char GOAL = 'G';
    private final char MARKED = '+';
    private final char UNMARKED = 'x';
    private char[][] maze;
    private ArrayList<String> mazePath = new ArrayList<>();
    private int numCellsVisited = 0;
    private int mazesSolved = 0;
    private int mazesTried = 0;

    public boolean solveMaze(char[][] maze) {
        this.maze = maze;
        int row = 0;
        int col = 0;
        for(int i = 0; i < maze.length; i++) {
            for(int j = 0; j < maze[i].length; j++) {
                if(maze[i][j] == START) {
                    row = i;
                    col = j;
                    break;
                }
            }
        }

        mazesTried++;
        mazePath.clear();
        if(findPath(col,row)) {
            mazesSolved++;
            return true;
        }

        return false;

    }

    private boolean findPath(int col, int row) {

        if((maze[row][col] == GOAL)) {
            return true;
        }
        else {
            //TRY NORTH
            if((row-1 >= 0) && (maze[row-1][col] == OPEN || maze[row-1][col] == GOAL)) {
                if(maze[row][col] == START) {
                    mazePath.add("North");
                    return findPath(col,row-1);
                }
                else {
                    maze[row][col] = MARKED;
                    numCellsVisited++;
                    mazePath.add("North");
                    return findPath(col,row-1);
                }
            }
            //TRY EAST
            if((col+1 < maze[0].length) && (maze[row][col+1] == OPEN || maze[row][col+1] == GOAL)) {
                if(maze[row][col] == START) {
                    mazePath.add("East");
                    return findPath(col+1,row);
                }
                else {
                    maze[row][col] = MARKED;
                    numCellsVisited++;
                    mazePath.add("East");
                    return findPath(col+1,row);
                }
            }
            //TRY SOUTH
            if((row+1 < maze.length) && (maze[row+1][col] == OPEN || maze[row+1][col] == GOAL)) {
                if(maze[row][col] == START) {
                    mazePath.add("South");
                    return findPath(col,row+1);
                }
                else {
                    maze[row][col] = MARKED;
                    numCellsVisited++;
                    mazePath.add("South");
                    return findPath(col,row+1);
                }
            }
            //TRY WEST
            if((col-1 >= 0) && (maze[row][col-1] == OPEN || maze[row][col-1] == GOAL)) {
                if(maze[row][col] == START) {
                    mazePath.add("West");
                    return findPath(col-1,row);
                }
                else {
                    maze[row][col] = MARKED;
                    numCellsVisited++;
                    mazePath.add("West");
                    return findPath(col-1,row);
                }
            }

            //WHEN DEAD END --> CHECK PREVIOUS SQUARES

            if(!mazePath.isEmpty()) {
                if(mazePath.get(mazePath.size()-1).equals("North")) {
                    maze[row][col] = UNMARKED;
                    mazePath.remove(mazePath.size()-1);
                    return findPath(col,row+1);
                }
                if(mazePath.get(mazePath.size()-1).equals("East")) {
                    maze[row][col] = UNMARKED;
                    mazePath.remove(mazePath.size()-1);
                    return findPath(col-1,row);
                }
                if(mazePath.get(mazePath.size()-1).equals("South")) {
                    maze[row][col] = UNMARKED;
                    mazePath.remove(mazePath.size()-1);
                    return findPath(col,row-1);
                }
                if(mazePath.get(mazePath.size()-1).equals("West")) {
                    maze[row][col] = UNMARKED;
                    mazePath.remove(mazePath.size()-1);
                    return findPath(col+1,row);
                }
            }

            return false;

        }

    }

    public String[] getMoves() {

        if(!mazePath.isEmpty()) {
            String[] moves = new String[mazePath.size()];
            for(int i = 0; i < moves.length; i++) {
                moves[i] = mazePath.get(i);
            }
            return moves;
        }

        return null;

    }

    public int getNumCellsVisited() {
        return numCellsVisited;
    }

    public double getPerformance() {
        return (double)mazesSolved / mazesTried;
    }
}
