package Lec_7;

import java.util.*;

public class Check_for_Anagrams {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi 1: ");
        String s1 = sc.nextLine();

        System.out.print("Nhap chuoi 2: ");
        String s2 = sc.nextLine();

        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Hai chuoi la Anagrams.");
        } else {
            System.out.println("Hai chuoi khong phai Anagrams.");
        }
    }
}
