
public class WaterTappingProblem {
    public static int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int totalWater = 0;

        while (left < right) {
            
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    
                    leftMax = height[left];
                } else {
                    
                    totalWater += leftMax - height[left];
                }
                left++; 
            } else {
                
                if (height[right] >= rightMax) {
                    
                    rightMax = height[right];
                } else {
            
                    totalWater += rightMax - height[right];
                }
                right--; 
            }
        }

        return totalWater;
    }

    public static void main(String[] args) {
        int[] heightMap1 = {3, 0, 2, 0, 4};
        System.out.print("Heights: {3, 0, 2, 0, 4} -> ");
        System.out.println("Trapped Water: " + trap(heightMap1) + " units");

        int[] heightMap2 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.print("Heights: {0, 1, 0, 2, ...} -> ");
        System.out.println("Trapped Water: " + trap(heightMap2) + " units"); 
    }
}