package Cau2;
import java.util.Scanner;

public class Cau2_Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số phần tử n: ");
                int n = sc.nextInt();
                int[] arr = new int[n];

        System.out.println("Nhập các phần tử:");
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

        System.out.print("Nhập vị trí cần xóa: ");
                int x = sc.nextInt();

        int k = 0;

        for (int i = 0; i < arr.length; i++) {
            if (i != x) {
                arr[k] = arr[i];
                k++;
            }

        }

        System.out.print("Mảng sau khi xóa: ");
        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}


