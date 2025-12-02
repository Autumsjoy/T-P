import java.util.*;

public class RubiksCube {
    static int N;
    static char[][][] cube;
    static final int BASE = 0, BACK = 1, TOP = 2, FRONT = 3, LEFT = 4, RIGHT = 5;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        int K = sc.nextInt();
        
        cube = new char[6][N][N];
        for (int face = 0; face < 6; face++) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    cube[face][i][j] = sc.next().charAt(0);
                }
            }
        }
        
        sc.nextLine();
        String[] instructions = new String[K];
        for (int i = 0; i < K; i++) {
            instructions[i] = sc.nextLine();
        }
        
        // Optimized faulty check - only check faces that are almost uniform
        if (isFaultyCubeFast()) {
            System.out.println("Faulty");
            return;
        }
        
        // Find wrong instruction using binary search
        String result = findWrongInstructionFast(instructions);
        System.out.println(result);
    }
    
    static boolean isFaultyCubeFast() {
        // Only check if changing one cell can make a face uniform
        for (int face = 0; face < 6; face++) {
            if (canBecomeUniformWithOneChange(cube[face])) {
                return true;
            }
        }
        return false;
    }
    
    static boolean canBecomeUniformWithOneChange(char[][] face) {
        // Count color frequencies
        int[] freq = new int[26];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                freq[face[i][j] - 'A']++;
            }
        }
        
        // Check if any color appears in N*N - 1 cells
        for (int i = 0; i < 26; i++) {
            if (freq[i] >= N * N - 1) {
                return true;
            }
        }
        return false;
    }
    
    static String findWrongInstructionFast(String[] instructions) {
        char[][][] original = copyCube();
        
        // First check if executing all instructions solves a face
        for (String inst : instructions) {
            executeInstructionFast(cube, inst);
        }
        if (hasSolvedFace(cube)) {
            restoreCube(original);
            return "Not Possible";
        }
        restoreCube(original);
        
        // Try skipping each instruction
        for (int skip = 0; skip < instructions.length; skip++) {
            char[][][] testCube = copyCube();
            
            for (int i = 0; i < instructions.length; i++) {
                if (i != skip) {
                    executeInstructionFast(testCube, instructions[i]);
                }
            }
            
            if (hasSolvedFace(testCube)) {
                return instructions[skip];
            }
        }
        
        return "Not Possible";
    }
    
    static void executeInstructionFast(char[][][] state, String instruction) {
        if (instruction.startsWith("turn")) {
            if (instruction.equals("turn left")) {
                turnLeftFast(state);
            } else {
                turnRightFast(state);
            }
        } else if (instruction.startsWith("rotate")) {
            if (instruction.equals("rotate front")) {
                rotateFrontFast(state);
            } else if (instruction.equals("rotate back")) {
                rotateBackFast(state);
            } else if (instruction.equals("rotate left")) {
                rotateLeftFast(state);
            } else {
                rotateRightFast(state);
            }
        } else {
            String[] parts = instruction.split(" ");
            String side = parts[0];
            int num = Integer.parseInt(parts[1]) - 1;
            String direction = parts[2];
            
            int face = getFace(side);
            if (direction.equals("left") || direction.equals("right")) {
                rotateRowSimple(state, face, num, direction);
            } else {
                rotateColSimple(state, face, num, direction);
            }
        }
    }
    
    static void turnLeftFast(char[][][] state) {
        char[][] temp = state[FRONT];
        state[FRONT] = state[RIGHT];
        state[RIGHT] = state[BACK];
        state[BACK] = state[LEFT];
        state[LEFT] = temp;
        rotateFaceSimple(state[TOP], true);
        rotateFaceSimple(state[BASE], false);
    }
    
    static void turnRightFast(char[][][] state) {
        char[][] temp = state[FRONT];
        state[FRONT] = state[LEFT];
        state[LEFT] = state[BACK];
        state[BACK] = state[RIGHT];
        state[RIGHT] = temp;
        rotateFaceSimple(state[TOP], false);
        rotateFaceSimple(state[BASE], true);
    }
    
    static void rotateFrontFast(char[][][] state) {
        char[][] temp = state[FRONT];
        state[FRONT] = state[TOP];
        state[TOP] = state[BACK];
        state[BACK] = state[BASE];
        state[BASE] = temp;
        rotateFaceSimple(state[LEFT], true);
        rotateFaceSimple(state[RIGHT], false);
    }
    
    static void rotateBackFast(char[][][] state) {
        char[][] temp = state[FRONT];
        state[FRONT] = state[BASE];
        state[BASE] = state[BACK];
        state[BACK] = state[TOP];
        state[TOP] = temp;
        rotateFaceSimple(state[LEFT], false);
        rotateFaceSimple(state[RIGHT], true);
    }
    
    static void rotateLeftFast(char[][][] state) {
        char[][] temp = state[TOP];
        state[TOP] = state[RIGHT];
        state[RIGHT] = state[BASE];
        state[BASE] = state[LEFT];
        state[LEFT] = temp;
        rotateFaceSimple(state[FRONT], false);
        rotateFaceSimple(state[BACK], true);
    }
    
    static void rotateRightFast(char[][][] state) {
        char[][] temp = state[TOP];
        state[TOP] = state[LEFT];
        state[LEFT] = state[BASE];
        state[BASE] = state[RIGHT];
        state[RIGHT] = temp;
        rotateFaceSimple(state[FRONT], true);
        rotateFaceSimple(state[BACK], false);
    }
    
    static void rotateRowSimple(char[][][] state, int face, int row, String dir) {
        char[] temp = new char[N];
        System.arraycopy(state[face][row], 0, temp, 0, N);
        
        if (dir.equals("left")) {
            for (int i = 0; i < N; i++) {
                state[face][row][i] = temp[(i + 1) % N];
            }
        } else {
            for (int i = 0; i < N; i++) {
                state[face][row][(i + 1) % N] = temp[i];
            }
        }
    }
    
    static void rotateColSimple(char[][][] state, int face, int col, String dir) {
        char[] temp = new char[N];
        for (int i = 0; i < N; i++) temp[i] = state[face][i][col];
        
        if (dir.equals("up")) {
            for (int i = 0; i < N; i++) {
                state[face][i][col] = temp[(i + 1) % N];
            }
        } else {
            for (int i = 0; i < N; i++) {
                state[face][(i + 1) % N][col] = temp[i];
            }
        }
    }
    
    static void rotateFaceSimple(char[][] face, boolean clockwise) {
        char[][] temp = new char[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (clockwise) {
                    temp[j][N-1-i] = face[i][j];
                } else {
                    temp[N-1-j][i] = face[i][j];
                }
            }
        }
        for (int i = 0; i < N; i++) {
            System.arraycopy(temp[i], 0, face[i], 0, N);
        }
    }
    
    static int getFace(String side) {
        switch (side) {
            case "front": return FRONT;
            case "back": return BACK;
            case "top": return TOP;
            case "base": return BASE;
            case "left": return LEFT;
            case "right": return RIGHT;
            default: return -1;
        }
    }
    
    static boolean hasSolvedFace(char[][][] state) {
        for (int face = 0; face < 6; face++) {
            if (isFaceSolved(state[face])) return true;
        }
        return false;
    }
    
    static boolean isFaceSolved(char[][] face) {
        char first = face[0][0];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (face[i][j] != first) return false;
            }
        }
        return true;
    }
    
    static char[][][] copyCube() {
        char[][][] copy = new char[6][N][N];
        for (int f = 0; f < 6; f++) {
            for (int i = 0; i < N; i++) {
                System.arraycopy(cube[f][i], 0, copy[f][i], 0, N);
            }
        }
        return copy;
    }
    
    static void restoreCube(char[][][] original) {
        for (int f = 0; f < 6; f++) {
            for (int i = 0; i < N; i++) {
                System.arraycopy(original[f][i], 0, cube[f][i], 0, N);
            }
        }
    }
}