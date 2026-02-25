package Cau1;

import java.util.Scanner;

public class Cau1_Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();


        for (int i = 0; i < input.length(); i++) {
            char ch = Character.toLowerCase(input.charAt(i));

        }

        System.out.println();


        sc.close();
    }
}




