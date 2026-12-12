import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int rows = random.nextInt(5) * 2 + 5;
        int cols = random.nextInt(5) * 2 + 5;
        char[][] maze = generateMaze(rows, cols);
        int[] playerPos = {1,1};
        int[] inputDirection = {0,0};
        boolean hasWon = false;

        while (!hasWon) {
            printMaze(maze);

            System.out.print("Move: ");
            String move = sc.nextLine();
            switch (move.toUpperCase()) {
                case "W":
                    inputDirection[1] = -1;
                    break;
                case "S":
                    inputDirection[1] = 1;
                    break;
                case "A":
                    inputDirection[0] = -1;
                    break;
                case "D":
                    inputDirection[0] = 1;
                    break;
                default:
                    System.out.println("Invalid move");
            }

            hasWon = move(maze, playerPos, inputDirection);

            if (hasWon) {
                System.out.println("Congratulations! You won!");
                break;
            }

            inputDirection[0] = 0;
            inputDirection[1] = 0;
        }

    }

    public static void printMaze(char[][] maze){
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean move(char[][] maze, int[] playerPos, int[] inputDirection) {
        char destination = maze[playerPos[0] + inputDirection[1]][playerPos[1] + inputDirection[0]];
        if(destination == 'E') {
            return true;
        }
        else if (destination == '#') {
            System.out.println("Invalid move!");
        }
        else {
            maze[playerPos[0]][playerPos[1]] = '.';
            maze[playerPos[0] + inputDirection[1]][playerPos[1] +  inputDirection[0]] = 'P';
            playerPos[0] += inputDirection[1];
            playerPos[1] += inputDirection[0];
        }
        return false;
    }





    public static char[][] generateMaze(int rows, int cols) {
        char[][] maze = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                maze[i][j] = '#';
            }
        }

        Random random = new Random();

        generatePath(maze, 1, 1, random);

        maze[1][1] = 'P';
        maze[rows - 2][cols - 2] = 'E';

        return maze;
    }

    public static void generatePath(char[][] maze, int row, int col, Random random) {

        int[][] directions = {
                {-2, 0},
                {2, 0},
                {0, -2},
                {0, 2}
        };
        for (int i = 0; i < directions.length; i++) {

            int randomIndex = random.nextInt(directions.length);

            int[] temp = directions[i];
            directions[i] = directions[randomIndex];
            directions[randomIndex] = temp;
        }
        for (int i = 0; i < directions.length; i++) {

            int newRow = row + directions[i][0];
            int newCol = col + directions[i][1];

            if (newRow > 0 && newRow < maze.length - 1 &&
                    newCol > 0 && newCol < maze[0].length - 1 &&
                    maze[newRow][newCol] == '#') {

                maze[row + directions[i][0] / 2]
                        [col + directions[i][1] / 2] = '.';
                maze[newRow][newCol] = '.';

                generatePath(maze, newRow, newCol, random);
            }
        }
    }

}
