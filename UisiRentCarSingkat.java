import java.util.Scanner;
import javax.swing.*;

public class UisiRentCarSingkat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("===== UISI RENT CAR =====");
        System.out.print("Nama Penyewa : ");
        String nama = in.nextLine();

        System.out.println("\n1. Avanza Rp350000/hari, 2. Innova Rp500000/hari, 3. Brio Rp300000/hari");
        int pilih;
        do {
            System.out.print("pilih mobil : ");
            while (!in.hasNextInt()) { System.out.print("masukkan angka : "); in.next(); }
            pilih = in.nextInt();
        } while (pilih < 1 || pilih > 3);

        String mobil = "";
        int harga = 0;
        switch (pilih) {
            case 1: mobil = "Avanza"; harga = 350000; break;
            case 2: mobil = "Innova"; harga = 500000; break;
            case 3: mobil = "Brio";   harga = 300000; break;
        }

        int hari;
        do {
            System.out.print("lama sewa (hari) : ");
            while (!in.hasNextInt()) { System.out.print("masukkan angka : "); in.next(); }
            hari = in.nextInt();
            if (hari < 1) System.out.println("lama sewa tidak valid, minimal 1 hari");
        } while (hari < 1);

        JRadioButton lepas = new JRadioButton("Lepas Kunci", true);
        JRadioButton sopir = new JRadioButton("Dengan Sopir (Rp150000/hari)");
        ButtonGroup grup = new ButtonGroup();
        grup.add(lepas);
        grup.add(sopir);
        JCheckBox bbm = new JCheckBox("BBM Penuh (Rp100000)");
        JCheckBox asuransi = new JCheckBox("Asuransi (Rp50000/hari)");
        JOptionPane.showMessageDialog(null,
                new Object[]{"Layanan:", lepas, sopir, "Tambahan:", bbm, asuransi},
                "Opsi Sewa", JOptionPane.PLAIN_MESSAGE);

        int sewa = harga * hari;
        int biayaSopir = sopir.isSelected() ? 150000 * hari : 0;
        int biayaBbm = bbm.isSelected() ? 100000 : 0;
        int biayaAsuransi = asuransi.isSelected() ? 50000 * hari : 0;
        int subtotal = sewa + biayaSopir + biayaBbm + biayaAsuransi;

        int diskon = 0;
        if (hari >= 3) diskon = sewa / 10;
        int total = subtotal - diskon;

        int bayar;
        do {
            System.out.print("Total Rp" + total + " | Uang Bayar : Rp");
            bayar = in.nextInt();
        } while (bayar < total);

        System.out.println();
        for (int i = 0; i < 40; i++) System.out.print("-");
        System.out.println("\n          BUKTI PENYEWAAN");
        System.out.println("Penyewa   : " + nama);
        System.out.println("Mobil     : " + mobil);
        System.out.println("Lama sewa : " + hari + " hari");
       
    }
}