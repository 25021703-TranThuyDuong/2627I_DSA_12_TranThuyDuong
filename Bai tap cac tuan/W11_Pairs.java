import java.util.*;

public class W11_Pairs {

    public static int pairs(int k, List<Integer> arr) {
        HashSet<Integer> set = new HashSet<>(arr);

        int count = 0;

        for (int n : set) {
            if (set.contains(n + k)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        List<Integer> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        System.out.println(pairs(k, arr));

        sc.close();
    }
}