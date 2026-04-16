import java.util.ArrayList;
import java.util.List;

public class SalamanderSearch {
    public static void main(String[] args) {
        char[][] enclosure1 = {
            {'.','.','.','.','.','.'},
            {'W','.','W','W','.','.'},
            {'.','.','W','.','.','W'},
            {'f','W','.','.','W','.'},
            {'W','.','W','s','.','.'},
        };

        canReach(enclosure1);

        char[][] enclosure2 = {
            {'.','.','.','.','.','.'},
            {'W','W','W','W','s','.'},
            {'.','.','W','.','.','W'},
            {'f','W','.','.','W','.'},
            {'W','.','W','.','.','.'},
        };
    }

    /**
     * Returns whether a salamander can reach the food in an enclosure.
     * 
     * The enclosure is represented by a rectangular char[][] that contains
     * ONLY the following characters:
     * 
     * 's': represents the starting location of the salamander
     * 'f': represents the location of the food
     * 'W': represents a wall
     * '.': represents an empty space the salamander can walk through
     * 
     * The salamander can move one square at a time: up, down, left, or right.
     * It CANNOT move diagonally.
     * It CANNOT move off the edge of the enclosure.
     * It CANNOT move onto a wall.
     * 
     * This method should return true if there is any sequence of steps that
     * the salamander could take to reach food.
     * 
     * @param enclosure
     * @return whether the salamander can reach the food
     * @throws IllegalArgumentException if the enclosure does not contain a salamander
     */
    public static boolean canReach(char[][] enclosure) {
        int[] salamanderLoc = salamanderLocation(enclosure);
        boolean[][] visited = new boolean[enclosure.length][enclosure[0].length];
        boolean reached = canReach(salamanderLoc, enclosure, visited);
        return reached;
    }

    private static boolean canReach(int[] currentLocation, char[][] enclosure, boolean[][]visited) {
        // Split the current location point x y to seperate vars
        int currR = currentLocation[0];
        int currC = currentLocation[1];

        // Base case checks
        if (enclosure[currR][currC] == 'f') return true;
        if (visited[currR][currC]) return false;
        
        // Add the location to visited list of locations
        visited[currR][currC] = true;

        // Return a list of valid locations from the current node
        List<int[]> validLocations = possibleMoves(enclosure, currentLocation);

        // For every possible location, check if we can reach the food
        for (int[] point : validLocations) {
            // Check if the food is reached, return true
            if (canReach(point, enclosure, visited)) return true;
        }

        // Food cannot be reached, return false
        return false;
    }

    public static List<int[]> possibleMoves(char[][] enclosure, int[] currentLocation) {
        int currR = currentLocation[0];
        int currC = currentLocation[1];
        List<int[]> validLocations = new ArrayList<>();

        // Handle up
        int newR = currR - 1;
        int newC = currC;
        if (!(newR < 0 || enclosure[newR][newC] == 'W')) { 
            validLocations.add(new int[] {newR, newC});
        }

        // Handle down
        newR = currR + 1;
        newC = currC;
        if (newR < enclosure.length && enclosure[newR][newC] != 'W') {
            validLocations.add(new int[] {newR, newC});
        }

        // Handle left
        newR = currR;
        newC = currC - 1;
        if (newC >= 0 && enclosure[newR][newC] != 'W') {
            validLocations.add(new int[] {newR, newC});
        }

        // Handle right
        newR = currR;
        newC = currC + 1;
        if (newC < enclosure[0].length && enclosure[newR][newC] != 'W') {
            validLocations.add(new int[] {newR, newC});
        }
        
        return validLocations;
    }

    // Return the [row, column] location of the salamander
    // Throw an illegal argument exception if there is not salamander
    public static int[] salamanderLocation(char[][] enclosure) {
        for (int r = 0; r < enclosure.length; r++) {
            for (int c = 0; c < enclosure[r].length; c++) {
                if (enclosure[r][c] == 's') return new int[] {r, c};
            }
        }
        throw new IllegalArgumentException("Salamander not found in enclosure.");
    }
}
