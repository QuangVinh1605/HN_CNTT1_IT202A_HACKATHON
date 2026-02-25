import java.util.Scanner;

public class cau1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = "";

        while (true) {
            System.out.print("Nhap email (gmail.com): ");
            email = sc.nextLine();

            if (email.contains("@gmail.com")) {
                System.out.println("Email hop le");
                break; // Thoát vòng lặp
            } else {
                System.out.println("Email sai nhap lai");
            }
        }

        System.out.println("Email ban da nhap la: " + email);
    }
}