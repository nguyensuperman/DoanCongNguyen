package Lec_7;

import java.util.*;

public class Find_the_Longest_Common_Substring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi 1: ");
        String s1 = sc.nextLine();
        System.out.print("Nhap chuoi 2: ");
        String s2 = sc.nextLine();

        String shorter = (s1.length() < s2.length()) ? s1 : s2;
        String longer = (s1.length() >= s2.length()) ? s1 : s2;

        String longestSub = "";
        for (int i = 0; i < shorter.length(); i++) {
            for (int j = i + 1; j <= shorter.length(); j++) {
                String sub = shorter.substring(i, j);
                if (longer.contains(sub) && sub.length() > longestSub.length()) {
                    longestSub = sub;
                }
            }
        }

        System.out.println("Chuoi con chung dai nhat: " + longestSub);
    }
}
