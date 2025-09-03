package Lec_7;

import java.util.*;

public class Format_a_Number_String {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi so: ");
        String number = sc.nextLine();

        StringBuilder sb = new StringBuilder(number);
        int count = 0;
        for (int i = sb.length() - 1; i > 0; i--) {
            count++;
            if (count == 3) {
                sb.insert(i, ",");
                count = 0;
            }
        }

        System.out.println("So sau khi dinh dang: " + sb.toString());
    }

}
