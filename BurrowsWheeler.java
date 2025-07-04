import edu.princeton.cs.algs4.BinaryStdIn;
import edu.princeton.cs.algs4.BinaryStdOut;

public class BurrowsWheeler {
    private static final int EXTENDED_ASCII = 256;

    public static void transform() {
        String s = BinaryStdIn.readString();
        CircularSuffixArray csa = new CircularSuffixArray(s);
        int first = 0;
        for (int i = 0; i < csa.length(); i++) {
            if (csa.index(i) == 0) {
                first = i;
                break;
            }
        }
        BinaryStdOut.write(first);
        for (int i = 0; i < csa.length(); i++) {
            int originalIndex = csa.index(i);
            char c = s.charAt((originalIndex + s.length() - 1) % s.length());
            BinaryStdOut.write(c);
        }
        BinaryStdOut.close();
    }

    public static void inverseTransform() {
        int first = BinaryStdIn.readInt();
        String t = BinaryStdIn.readString();
        int n = t.length();
        char[] sorted = t.toCharArray();
        java.util.Arrays.sort(sorted);
        int[] count = new int[EXTENDED_ASCII + 1];
        for (int i = 0; i < n; i++) count[t.charAt(i) + 1]++;
        for (int r = 0; r < EXTENDED_ASCII; r++) count[r + 1] += count[r];
        int[] next = new int[n];
        for (int i = 0; i < n; i++) next[count[t.charAt(i)]++] = i;
        for (int i = 0; i < n; i++) {
            BinaryStdOut.write(sorted[first]);
            first = next[first];
        }
        BinaryStdOut.close();
    }

    public static void main(String[] args) {
        if (args[0].equals("-")) transform();
        else if (args[0].equals("+")) inverseTransform();
    }
}
