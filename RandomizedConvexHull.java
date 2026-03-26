import java.util.*;
import java.awt.geom.Line2D;

public class RandomizedConvexHull {
    public void runRandomizedConvexHull(List<double []> arr, int n) {
        double[] p1 = arr.get(0);
        double[] p2 = arr.get(1); double[] p3 = arr.get(2);
        // TODO: do p1, p2 and p3 form a triangle?
        double c_x = (p1[0] + p2[0] + p3[0])/3; double c_y = (p1[1] + p2[1] + p3[1])/3;
        List<double []> postThreeArr = arr.subList(3, n);
        Collections.shuffle(postThreeArr);
        Map<double[], List<double []>> mp = new HashMap<>(Map.of());
        List<double[]> rotate = new ArrayList<>();
        rotate.add(p1); rotate.add(p2); rotate.add(p3); rotate.add(p1);
        for(int i=0; i<n-3; i++) { //TODO: more commonly used methods for iterating?
            //TODO: what if >1 edge is intersected by CPi?
            for(int j=0;j<3;j++) {
                int a=0, b=0; List<double[]> temp = new ArrayList<>();
                a = Line2D.relativeCCW(rotate.get(i)[0], rotate.get(i)[1], p2[0], p2[1], postThreeArr.get(i)[0],
                        postThreeArr.get(i)[1]);
                b = Line2D.relativeCCW(rotate.get(i+1)[0], rotate.get(i+1)[1], p2[0], p2[1], c_x,
                        c_y);
                temp.add(p1);
                temp.add(p2);
                if (a!=b) { mp.put(postThreeArr.get(i), temp); break; }
            }
        }
        for(int i=0;i<n-3;i++) {
            List<double[]> intersectedEdge = mp.get(postThreeArr.get(i));
            // cpi, pxpy

        }

    }
    
}
