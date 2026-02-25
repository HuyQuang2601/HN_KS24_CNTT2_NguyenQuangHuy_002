package Cau2;
import java.util.Scanner;

public class Cau2_Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số phần tử: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        int n = size + 1;
        int missNum = n * (n + 1) / 2;

        System.out.println("Số còn thiếu là: " + (missNum - sum));

        sc.close();
    }
}