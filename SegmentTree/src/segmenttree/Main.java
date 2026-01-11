import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();        // số phần tử
        int[] a = new int[n];

        for (int i = 0; i < n; i++)  // nhập mảng
            a[i] = sc.nextInt();

        SegmentTree st = new SegmentTree(a);

        // ví dụ test
        System.out.println(st.query(1, 3));
        st.update(2, 10);
        System.out.println(st.query(1, 3));
    }
}

//Input: 5
// 1 3 5 7 9
// OUTPUT
//15
//20