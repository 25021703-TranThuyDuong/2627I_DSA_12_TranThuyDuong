
import java.util.*;

public class W11_FindTheRunningMedian {

    static class Node implements Comparable<Node> {
        int value;
        int index;

        Node(int value, int index) {
            this.value = value;
            this.index = index;
        }

        public int compareTo(Node other) {
            if (this.value != other.value) {
                return Integer.compare(this.value, other.value);
            }
            return Integer.compare(this.index, other.index);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        TreeSet<Node> tree = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            tree.add(new Node(x, i));

            int size = tree.size();
            int middle = size / 2;

            Iterator<Node> it = tree.iterator();

            Node mid1 = null;
            Node mid2 = null;

            for (int j = 0; j <= middle; j++) {
                mid1 = mid2;
                mid2 = it.next();
            }

            if (size % 2 == 1) {
                System.out.printf("%.1f%n", (double) mid2.value);
            } else {
                System.out.printf("%.1f%n",
                        ((double) mid1.value + mid2.value) / 2);
            }
        }

        sc.close();
    }
}
