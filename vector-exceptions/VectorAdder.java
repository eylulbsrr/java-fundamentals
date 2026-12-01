import java.util.List;

public class VectorAdder {
    public static double[] add(List<double[]> vectors) throws DifferentVectorsLengthsException {
        int[] lengths = new int[vectors.size()];
        boolean sameLength = true;
        for (int i = 0; i < vectors.size(); i++) {
            lengths[i] = vectors.get(i).length;
            if (lengths[i] != lengths[0]) {
                sameLength = false;
            }
        }
        if (!sameLength) {
            throw new DifferentVectorsLengthsException(lengths);
        }

        double[] sum = new double[lengths[0]];
        for (double[] vector : vectors) {
            for (int i = 0; i < sum.length; i++) {
                sum[i] += vector[i];
            }
        }
        return sum;
    }
}
