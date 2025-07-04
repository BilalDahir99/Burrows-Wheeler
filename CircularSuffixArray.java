import edu.princeton.cs.algs4.BinaryStdIn;
import edu.princeton.cs.algs4.BinaryStdOut;

public class CircularSuffixArray {
    private final int[] index;
    private final String s;

    public CircularSuffixArray(String s) {
        if (s == null) throw new IllegalArgumentException();
        this.s = s;
        int n = s.length();
        index = new int[n];
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        java.util.Arrays.sort(order, (a, b) -> {
            for (int i = 0; i < n; i++) {
                char ca = s.charAt((a + i) % n);
                char cb = s.charAt((b + i) % n);
                if (ca != cb) return ca - cb;
            }
            return 0; // Equal if full rotation matches
        });
        for (int i = 0; i < n; i++) index[i] = order[i];
    }

    public int length() {
        return s.length();
    }

    public int index(int i) {
        if (i < 0 || i >= s.length()) throw new IllegalArgumentException();
        return index[i];
    }

    public static void main(String[] args) {
        String s = BinaryStdIn.readString();
        CircularSuffixArray csa = new CircularSuffixArray(s);
        for (int i = 0; i < csa.length(); i++) {
            BinaryStdOut.write(csa.index(i));
        }
        BinaryStdOut.close();
    }
}
