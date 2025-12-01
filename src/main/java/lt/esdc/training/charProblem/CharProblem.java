package lt.esdc.training.charProblem;

import java.util.ArrayList;
import java.util.Arrays;

public class CharProblem {
    static void main(String[] args) {
        init();
    }

    static void init() {
        System.out.println(herOld("9 years old"));
        System.out.println(Arrays.toString(digitize(33445566)));
        System.out.println(removeChars("eloquent"));
        System.out.println(greet("mike", "mik"));
        System.out.println(correct("IF-RUDYARD KIPLING STEPHEN HAWKING - A BRIEF HISTORY OF TIME"));
        System.out.println(Arrays.toString(between(1, 4)));
        System.out.println(evenBetween(1, 10));
    }

    static int herOld(String str) {
        return Character.getNumericValue(str.charAt(0));
    }

    static int[] digitize(int number) {
        String string = new StringBuilder(String.valueOf(number)).reverse().toString();
        int[] arr = new int[string.length()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = string.charAt(i) - '0';
        }
        return arr;
    }

    static String removeChars(String str) {
        return str.substring(1, str.length() - 1);
    }

    static String greet(String name, String owner) {
        return owner.equals(name) ? "Hello boss" : "Helo guest";
    }

    static String correct(String text) {
        return text.toUpperCase().replace("S", "5").replace("I", "1").replace("O", "0");
    }

    static int[] between(int a, int b) {
        int[] arr = new int[b - a + 1];
        for (int i = 0; i < arr.length; i++) {
            arr[i] += i + a;
        }
        return arr;
    }

    static ArrayList<Integer> evenBetween(int a, int b) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = a; i <= b; i++) {
            if (i % 2 == 0) list.add(i);
        }
        return list;

    }
}
