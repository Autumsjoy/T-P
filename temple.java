import java.util.*;

public class Temple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine().trim());
        
        String[] rings = new String[N];
        for (int i = 0; i < N; i++) {
            rings[i] = sc.nextLine().trim();
        }
        
        System.out.println(findMinPath(rings, N));
    }
    
    private static int findMinPath(String[] rings, int N) {
        int[][] dp = new int[N][];
        for (int i = 0; i < N; i++) {
            dp[i] = new int[rings[i].length()];
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }
        
        int len0 = rings[0].length();
        for (int i = 0; i < len0; i++) {
            if (rings[0].charAt(i) == '0') {
                dp[0][i] = 1;
            }
        }
        
        boolean updated = true;
        while (updated) {
            updated = false;
            
            for (int r = 0; r < N; r++) {
                int L = rings[r].length();
                for (int i = 0; i < L; i++) {
                    if (dp[r][i] == Integer.MAX_VALUE) continue;
                    
                    int left = (i - 1 + L) % L;
                    if (rings[r].charAt(left) == '0' && dp[r][left] > dp[r][i] + 1) {
                        dp[r][left] = dp[r][i] + 1;
                        updated = true;
                    }
                    
                    int right = (i + 1) % L;
                    if (rings[r].charAt(right) == '0' && dp[r][right] > dp[r][i] + 1) {
                        dp[r][right] = dp[r][i] + 1;
                        updated = true;
                    }
                }
            }
            
            for (int r = 0; r < N - 1; r++) {
                int lenR = rings[r].length();
                int lenNext = rings[r + 1].length();
                int ratio = lenR / lenNext;
                
                for (int pos = 0; pos < lenR; pos++) {
                    if (dp[r][pos] == Integer.MAX_VALUE) continue;
                    
                    int nextPos = pos / ratio;
                    if (rings[r + 1].charAt(nextPos) == '0' && 
                        dp[r + 1][nextPos] > dp[r][pos] + 1) {
                        dp[r + 1][nextPos] = dp[r][pos] + 1;
                        updated = true;
                    }
                }
            }
            
            for (int r = 1; r < N; r++) {
                int lenR = rings[r].length();
                int lenPrev = rings[r - 1].length();
                int ratio = lenPrev / lenR;
                
                for (int pos = 0; pos < lenR; pos++) {
                    if (dp[r][pos] == Integer.MAX_VALUE) continue;
                    
                    for (int k = 0; k < ratio; k++) {
                        int prevPos = pos * ratio + k;
                        if (rings[r - 1].charAt(prevPos) == '0' && 
                            dp[r - 1][prevPos] > dp[r][pos] + 1) {
                            dp[r - 1][prevPos] = dp[r][pos] + 1;
                            updated = true;
                        }
                    }
                }
            }
        }
        
        int minRooms = Integer.MAX_VALUE;
        int lastLen = rings[N - 1].length();
        for (int pos = 0; pos < lastLen; pos++) {
            if (rings[N - 1].charAt(pos) == '0') {
                minRooms = Math.min(minRooms, dp[N - 1][pos]);
            }
        }
        
        return minRooms == Integer.MAX_VALUE ? -1 : minRooms;
    }
}