public class ArrayDemo {
    public static void main(String[] args) {
        System.out.println("=== 1D Array ===");
        int[] nums = {5, 10, 15, 20, 25};
        int sum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            System.out.println("Element " + i + ": " + nums[i]);
            sum += nums[i];
        }
        System.out.println("Sum: " + sum);
        
        System.out.println("\n=== 2D Array ===");
        int[][] marks = {
            {80, 70, 90},
            {60, 85, 75},
            {88, 92, 79}
        };
        
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("\n=== 3D Array ===");
        int[][][] data = {
            {{10, 20}, {30, 40}},
            {{50, 60}, {70, 80}}
        };
        
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < data[i].length; j++) {
                for (int k = 0; k < data[i][j].length; k++) {
                    System.out.print(data[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
}

