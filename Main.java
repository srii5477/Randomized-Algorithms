import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of points: ");
        // take input
        int n=scanner.nextInt();
        //TODO: implement convex hull as a cDLL
        List<double[]> arr = new ArrayList<>();
        System.out.println("Enter the coordinates of each point, the x and y coordinates separated by a space: ");
        for (int i = 0; i < n; i++) {
            double x, y;
            x = scanner.nextDouble();
            y = scanner.nextDouble();
            double[] temp = {x, y};
            arr.add(temp);
        }
        // TODO: check if the points form a polygon
        RandomizedConvexHull randomch = new RandomizedConvexHull();
        randomch.runRandomizedConvexHull(arr, n);
    }
}
