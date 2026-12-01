public class DifferentVectorsLengthsException extends Exception {
    private final int[] lengths;

    public DifferentVectorsLengthsException(int[] lengths) {
        super("The vectors have different lengths");
        this.lengths = lengths.clone();
    }

    public int[] getLengths() {
        return lengths.clone();
    }
}
