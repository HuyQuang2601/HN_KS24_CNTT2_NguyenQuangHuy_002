package Cau1;

import java.util.Scanner;

public class Cau1_Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine().toLowerCase();

        int maxCount = 0;
        char resultChar = ' ';

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            int count = 0;

            for (int j = 0; j < input.length(); j++) {
                if (input.charAt(j) != ch) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                resultChar = ch;
            }
        }

        System.out.println(resultChar);

        sc.close();
    }
}

