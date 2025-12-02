import java.util.*;

public class GravityGlide {
    static class Slide {
        int x1, y1, x2, y2;
        int lowerY, higherY;
        int lowerX, higherX;
        
        Slide(int x1, int y1, int x2, int y2) {
            this.x1 = x1; this.y1 = y1;
            this.x2 = x2; this.y2 = y2;
            
            // Determine which endpoint has lower Y (gravity pulls toward lower Y)
            if (y1 < y2) {
                lowerY = y1; lowerX = x1;
                higherY = y2; higherX = x2;
            } else {
                lowerY = y2; lowerX = x2;
                higherY = y1; higherX = x1;
            }
        }
        
        boolean contains(int x, int y) {
            // Check if point is on this 45° line segment
            if (Math.abs((x - x1) - (y - y1)) != 0) return false;
            if (Math.abs((x - x2) - (y - y2)) != 0) return false;
            
            int minX = Math.min(x1, x2);
            int maxX = Math.max(x1, x2);
            int minY = Math.min(y1, y2);
            int maxY = Math.max(y1, y2);
            
            return x >= minX && x <= maxX && y >= minY && y <= maxY;
        }
        
        // Move ball one step along this slide toward lower Y
        void moveAlong(int[] pos) {
            if (pos[0] == lowerX && pos[1] == lowerY) return;
            
            // Move toward lower endpoint
            if (pos[0] < lowerX) pos[0]++;
            else if (pos[0] > lowerX) pos[0]--;
            
            if (pos[1] < lowerY) pos[1]++;
            else if (pos[1] > lowerY) pos[1]--;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        Slide[] slides = new Slide[N];
        for (int i = 0; i < N; i++) {
            slides[i] = new Slide(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());
        }
        
        int x = sc.nextInt();
        int y = sc.nextInt();
        int energy = sc.nextInt();
        
        // Main simulation
        while (energy > 0 && y > 0) {
            // Find slides containing current position
            List<Slide> onSlides = new ArrayList<>();
            for (Slide s : slides) {
                if (s.contains(x, y)) {
                    onSlides.add(s);
                }
            }
            
            if (onSlides.isEmpty()) {
                // Gravity fall - move down (decrease Y)
                y--;
            } else if (onSlides.size() == 1) {
                // Move along slide
                Slide s = onSlides.get(0);
                int prevX = x, prevY = y;
                s.moveAlong(new int[]{x, y});
                
                // Consume energy only if position changed
                if (x != prevX || y != prevY) {
                    energy--;
                }
            } else {
                // Stuck - spend x*y energy
                int cost = x * y;
                if (energy < cost) break;
                energy -= cost;
                if (energy <= 0) break;
                
                // After unlock, move along first slide
                Slide s = onSlides.get(0);
                int prevX = x, prevY = y;
                s.moveAlong(new int[]{x, y});
                
                if (x != prevX || y != prevY) {
                    energy--;
                }
            }
        }
        
        System.out.println(x + " " + y);
    }
}