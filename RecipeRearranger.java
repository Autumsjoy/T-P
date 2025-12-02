import java.util.*;

public class RecipeRearranger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine().trim());
        sc.nextLine();
        
        String[] shuffled = new String[N];
        for (int i = 0; i < N; i++) {
            shuffled[i] = sc.nextLine();
        }
        
        sc.nextLine();
        String[] original = new String[N];
        for (int i = 0; i < N; i++) {
            original[i] = sc.nextLine();
        }
        
        int[] shuffledIndices = new int[N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (shuffled[i].equals(original[j])) {
                    shuffledIndices[i] = j;
                    break;
                }
            }
        }
        
        int[] target = new int[N];
        for (int i = 0; i < N; i++) target[i] = i;
        
        if (Arrays.equals(shuffledIndices, target)) {
            System.out.println(0);
            return;
        }
        
        Queue<int[]> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        
        queue.offer(shuffledIndices);
        visited.add(Arrays.toString(shuffledIndices));
        int steps = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int s = 0; s < size; s++) {
                int[] current = queue.poll();
                
                for (int i = 0; i < N; i++) {
                    for (int j = i; j < N; j++) {
                        int blockLen = j - i + 1;
                        
                        for (int k = 0; k <= N - blockLen; k++) {
                            if (k >= i && k <= j) continue;
                            
                            int[] newState = moveBlock(current, i, j, k);
                            String stateStr = Arrays.toString(newState);
                            
                            if (Arrays.equals(newState, target)) {
                                System.out.println(steps + 1);
                                return;
                            }
                            
                            if (!visited.contains(stateStr)) {
                                visited.add(stateStr);
                                queue.offer(newState);
                            }
                        }
                    }
                }
            }
            steps++;
        }
        
        sc.close();
    }
    
    private static int[] moveBlock(int[] arr, int i, int j, int k) {
        int[] result = new int[arr.length];
        int idx = 0;
        
        for (int p = 0; p < k; p++) {
            if (p < i || p > j) result[idx++] = arr[p];
        }
        
        for (int p = i; p <= j; p++) result[idx++] = arr[p];
        
        for (int p = k; p < arr.length; p++) {
            if (p < i || p > j) result[idx++] = arr[p];
        }
        
        return result;
    }
}