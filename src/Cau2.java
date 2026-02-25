import java.util.Scanner;

public class Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] mang = new int[100];
        int n;
        // Nhập số lượng phần tử (giới hạn 100)
        System.out.print("Nhap so luong phan tu (toi da 100): ");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu" + (i + 1) + ":");
            mang[i] = sc.nextInt();
        }
        System.out.print("Ket qua sau khi loai bo trung: ");

        for (int i = 0; i < n; i++) {
            boolean daTrung = false;

            // Kiểm tra xem số này đã xuất hiện trước đó
            for (int j = 0; j < i; j++) {
                if (mang[i] == mang[j]) {
                    daTrung = true; // Đã thấy số này ở phía trước
                    break;
                }
            }
            if (daTrung == false) {
                System.out.print(mang[i] + " ");
            }
        }
        System.out.println();
    }
}