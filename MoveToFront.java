import edu.princeton.cs.algs4.BinaryStdIn;
import edu.princeton.cs.algs4.BinaryStdOut;

public class MoveToFront {
    private static final int EXTENDED_ASCII = 256;
    private char[] alphabet;

    public MoveToFront() {
        alphabet = new char[EXTENDED_ASCII];
        for (int i = 0; i < EXTENDED_ASCII; i++) {
            alphabet[i] = (char) i;
        }
    }

    public static void encode() {
        MoveToFront mtf = new MoveToFront();
        while (!BinaryStdIn.isEmpty()) {
            char c = BinaryStdIn.readChar();
            int index = mtf.findIndex(c);
            mtf.moveToFront(c, index);
            BinaryStdOut.write(index, 8);
        }
        BinaryStdOut.close();
    }

    public static void decode() {
        MoveToFront mtf = new MoveToFront();
        while (!BinaryStdIn.isEmpty()) {
            int index = BinaryStdIn.readInt(8);
            char c = mtf.alphabet[index];
            BinaryStdOut.write(c);
            mtf.moveToFront(c, index);
        }
        BinaryStdOut.close();
    }

    private int findIndex(char c) {
        for (int i = 0; i < EXTENDED_ASCII; i++) {
            if (alphabet[i] == c) return i;
        }
        throw new IllegalArgumentException("Symbol not in alphabet");
    }

    private void moveToFront(char c, int index) {
        if (index == 0) return;
        char[] newAlphabet = new char[EXTENDED_ASCII];
        newAlphabet[0] = c;
        System.arraycopy(alphabet, 0, newAlphabet, 1, index);
        System.arraycopy(alphabet, index + 1, newAlphabet, index + 1, EXTENDED_ASCII - index - 1);
        alphabet = newAlphabet;
    }

    public static void main(String[] args) {
        if (args[0].equals("-")) encode();
        else if (args[0].equals("+")) decode();
    }
}
