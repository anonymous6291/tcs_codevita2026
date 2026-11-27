package tcs.question1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    /*
        Question 1
    */

    static void solve() throws Exception {
        // Solution
    }

    static BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
    );

    static StringTokenizer st;
    static StringBuilder out = new StringBuilder();

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    static String nextLine() throws IOException {
        st = null;
        return br.readLine();
    }

    public static void main(String[] args) throws Exception {
        solve();
        System.out.print(out);
    }

    public static void test(String input) throws Exception {
        st = new StringTokenizer(input);
        br = null;
        solve();
        System.out.print(out);
    }

    static void print(boolean b) {
        out.append(b);
    }

    static void print(char c) {
        out.append(c);
    }

    static void print(int i) {
        out.append(i);
    }

    static void print(long l) {
        out.append(l);
    }

    static void print(float f) {
        out.append(f);
    }

    static void print(double d) {
        out.append(d);
    }

    static void print(char[] s) {
        out.append(s);
    }

    static void print(String s) {
        out.append(s);
    }

    static void print(Object obj) {
        out.append(obj);
    }

    static void println(boolean b) {
        out.append(b);
        out.append('\n');
    }

    static void println(char c) {
        out.append(c);
        out.append('\n');
    }

    static void println(int i) {
        out.append(i);
        out.append('\n');
    }

    static void println(long l) {
        out.append(l);
        out.append('\n');
    }

    static void println(float f) {
        out.append(f);
        out.append('\n');
    }

    static void println(double d) {
        out.append(d);
        out.append('\n');
    }

    static void println(char[] s) {
        out.append(s);
        out.append('\n');
    }

    static void println(String s) {
        out.append(s);
        out.append('\n');
    }

    static void println(Object obj) {
        out.append(obj);
        out.append('\n');
    }
}
