package D4T2;


import java.util.ArrayList;

public class RearrangePosNeg {
    public static void main(String[] args) {
        int[] a = {1, -2, 3, -4, 5, -6, 7};

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int x : a) {
            if (x >= 0) pos.add(x);
            else neg.add(x);
        }

        int i = 0, j = 0;

        while (i < pos.size() && j < neg.size()) {
            System.out.print(pos.get(i++) + " ");
            System.out.print(neg.get(j++) + " ");
        }

        while (i < pos.size())
            System.out.print(pos.get(i++) + " ");

        while (j < neg.size())
            System.out.print(neg.get(j++) + " ");
    }
}