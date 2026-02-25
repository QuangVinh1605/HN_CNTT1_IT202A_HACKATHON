import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String chuoi = sc.nextLine();
        char[] mang = chuoi.toCharArray();

        // Luôn viết hoa chữ cái đầu tiên của chuỗi
        if (mang.length > 0 && Character.isLetter(mang[0])) {
            mang[0] = Character.toUpperCase(mang[0]);
        }
        for (int i = 0; i < mang.length - 1; i++) {
            // Nếu ký tự hiện tại là dấu cách
            if (mang[i] == ' ') {
                if (Character.isLetter(mang[i + 1])) {
                    mang[i + 1] = Character.toUpperCase(mang[i + 1]);
                }
            }
        }
        String ketQua = String.valueOf(mang);
        System.out.println("Ket qua: " + ketQua);
    }
}