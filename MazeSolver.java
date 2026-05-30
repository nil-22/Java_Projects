public class MazeSolver {

	public static boolean solve(byte[][] maze, int row, int col) {
        
        if (row < 0 || col < 0 || row >= maze.length || col >= maze.length) {
            return false;
            //prüft erst Grenzen
        }
        if (maze[row][col] == 0 || maze[row][col] == 2) {
            return false;
        }
        if (maze[row][col] == 3) {
            return true;
        }
        maze[row][col] = 2;
        if (solve(maze, row, col - 1)) {
            return true;
        }
        if (solve(maze, row + 1, col)) {
            return true;
        }
        maze[row][col] = 1;
        return false;
        // bei Sackgasse Zug zurücknehmen
    }

	public static void draw(byte[][] maze) {
        int n = maze.length;

        StdDraw.setXscale(0, n);
        StdDraw.setYscale(0, n);
        StdDraw.clear();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (maze[row][col] == 0) {
                    StdDraw.setPenColor(StdDraw.GRAY);
                } else if (maze[row][col] == 1) {
                    StdDraw.setPenColor(StdDraw.WHITE);
                } else if (maze[row][col] == 2) {
                    StdDraw.setPenColor(StdDraw.GREEN);
                } else if (maze[row][col] == 3) {
                    StdDraw.setPenColor(StdDraw.BLUE);
                }
                double x = col + 0.5;
                double y = n - row - 0.5;
                // Quadrat:
                StdDraw.filledSquare(x, y, 0.5);
                // Umrandung:
                StdDraw.setPenColor(StdDraw.BLACK);
                StdDraw.square(x, y, 0.5);
            }
        }

        StdDraw.show();
    }
	}
	
	/*
	Hier können Sie bei Bedarf weitere Methoden oder Konstanten
	unterbringen ...
	*/
