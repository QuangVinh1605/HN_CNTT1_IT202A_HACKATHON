import java.util.Scanner;

public class cau2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] mang = new int[100];
        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + i + ": ");
            mang[i] = sc.nextInt();
        }
        int doDaiHienTai = 1;
        int doDaiMax = 1;
        int viTriBatDauMax = 0;
        int viTriBatDauHienTai = 0;
        // Duyet tu phan tu thu 2
        for (int i = 1; i < n; i++) {
            if (mang[i] == mang[i - 1] + 1) {
                doDaiHienTai++;
            } else {
                if (doDaiHienTai > doDaiMax) {
                    doDaiMax = doDaiHienTai;
                    viTriBatDauMax = viTriBatDauHienTai;
                }
                doDaiHienTai = 1;viTriBatDauHienTai = i;
            }
        }
        if (doDaiHienTai > doDaiMax) {
            doDaiMax = doDaiHienTai;
            viTriBatDauMax = viTriBatDauHienTai;
        }

        // In ket qua
        System.out.println("Chuoi lien tiep dai nhat co " + doDaiMax + " so.");
        System.out.print("Cac so do la: ");
        for (int i = viTriBatDauMax; i < viTriBatDauMax + doDaiMax; i++) {
            System.out.print(mang[i] + " ");
        }
        System.out.println();
    }
}