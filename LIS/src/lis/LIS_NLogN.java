package lis;

import java.util.*;

public class LIS_NLogN {

    // lower_bound: vị trí đầu tiên >= key
    private static int lowerBound(int[] arr, int size, int key) {
        int left = 0, right = size;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid;
        }
        return left;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // đọc n (dòng 1)
        int n = sc.nextInt();

        // đọc mảng (dòng 2)
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int[] tails = new int[n];    // tails[i]: kết thúc nhỏ nhất của LIS dài i+1
        int[] pos = new int[n];      // vị trí của a[i] trong tails
        int[] prev = new int[n];     // truy vết LIS

        int length = 0;

        // xây dựng LIS
        for (int i = 0; i < n; i++) {
            int idx = lowerBound(tails, length, a[i]);
            tails[idx] = a[i];
            pos[i] = idx;

            // tìm phần tử trước đó
            prev[i] = -1;
            if (idx > 0) {
                for (int j = i - 1; j >= 0; j--) {
                    if (pos[j] == idx - 1) {
                        prev[i] = j;
                        break;
                    }
                }
            }

            if (idx == length)
                length++;
        }

        // in độ dài LIS
        System.out.println(length);

        // truy vết in ra 1 LIS
        int last = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (pos[i] == length - 1) {
                last = i;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        while (last != -1) {
            stack.push(a[last]);
            last = prev[last];
        }

        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");
    }
}

//Input: 6
// 1 2 5 4 6 2
//Output: 4 
//       1 2 4 6