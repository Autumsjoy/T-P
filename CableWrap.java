import java.util.*;

public class CableWrap {
    static int N, M;
    static char[][] grid;
    static boolean[][] visited;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        sc.nextLine();
        
        grid = new char[N][M];
        for (int i = 0; i < N; i++) {
            String line = sc.nextLine().replace(" ", "");
            for (int j = 0; j < M; j++) {
                grid[i][j] = line.charAt(j);
            }
        }
        List<int[]> cableCells = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 'C') {
                    cableCells.add(new int[]{i, j});
                }
            }
        }
        List<List<int[]>> rodSegments = findRodSegments();
        
        int switches = 0;
        
        // if cablw wraps
        for (List<int[]> segment : rodSegments) {
            if (isCableWrappingRod(segment)) {
                switches++;
            }
        }
        
        System.out.println(switches);
    }
    
    static List<List<int[]>> findRodSegments() {
        boolean[][] visited = new boolean[N][M];
        List<List<int[]>> segments = new ArrayList<>();
        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 'R' && !visited[i][j]) {
                    List<int[]> segment = new ArrayList<>();
                    Queue<int[]> queue = new LinkedList<>();
                    queue.add(new int[]{i, j});
                    visited[i][j] = true;
                    segment.add(new int[]{i, j});
                    
                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int x = cell[0], y = cell[1];
                        
                        for (int d = 0; d < 4; d++) {
                            int nx = x + dx[d];
                            int ny = y + dy[d];
                            
                            if (nx >= 0 && nx < N && ny >= 0 && ny < M && 
                                !visited[nx][ny] && grid[nx][ny] == 'R') {
                                visited[nx][ny] = true;
                                queue.add(new int[]{nx, ny});
                                segment.add(new int[]{nx, ny});
                            }
                        }
                    }
                    
                    // is straight line hor or vert
                    if (isStraightLine(segment)) {
                        segments.add(segment);
                    }
                }
            }
        }
        
        return segments;
    }
    
    static boolean isStraightLine(List<int[]> segment) {
        if (segment.size() <= 1) return true;
        
  
        boolean sameX = true, sameY = true;
        int firstX = segment.get(0)[0];
        int firstY = segment.get(0)[1];
        
        for (int[] cell : segment) {
            if (cell[0] != firstX) sameX = false;
            if (cell[1] != firstY) sameY = false;
        }
        
        return sameX || sameY;
    }
    
    static boolean isCableWrappingRod(List<int[]> rodSegment) {
        
        
        if (rodSegment.isEmpty()) return false;
      
        boolean isHorizontal = true;
        int firstY = rodSegment.get(0)[1];
        for (int[] cell : rodSegment) {
            if (cell[1] != firstY) {
                isHorizontal = false;
                break;
            }
        }
        
        if (isHorizontal) {
           
            int y = rodSegment.get(0)[1];
            boolean cableAbove = false, cableBelow = false;
            
            for (int[] cell : rodSegment) {
                int x = cell[0];
              
                if (x > 0 && grid[x-1][y] == 'C') cableAbove = true;
                 
                if (x < N-1 && grid[x+1][y] == 'C') cableBelow = true;
            }
            
            return cableAbove && cableBelow;
        } else {
            
            int x = rodSegment.get(0)[0];
            boolean cableLeft = false, cableRight = false;
            for (int[] cell : rodSegment) {
                int y = cell[1];
                if (y > 0 && grid[x][y-1] == 'C') cableLeft = true;
                if (y < M-1 && grid[x][y+1] == 'C') cableRight = true;
            }
            
            return cableLeft && cableRight;
        }
    }
}