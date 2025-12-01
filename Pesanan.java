import java.util.ArrayList;
import java.io.*;

public class Pesanan {
    private ArrayList<MenuItem> itemDipesan = new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        itemDipesan.add(item);
    }

    public void tampilPesanan() {
        System.out.println("\n=== PESANAN ===");
        for (MenuItem m : itemDipesan)
            m.tampilMenu();
    }

    public double hitungTotal() {
        double total = 0;
        double diskon = 0;

        for (MenuItem m : itemDipesan) {
            if (m instanceof Diskon d) {
                diskon = d.getDiskon();
            } else {
                total += m.getHarga();
            }
        }
        return total - (total * (diskon / 100.0));
    }

    public void simpanStruk(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("=== STRUK PEMBAYARAN ===");
            for (MenuItem m : itemDipesan)
                pw.println(m.getNama() + " - Rp " + m.getHarga());

            pw.println("TOTAL AKHIR: Rp " + hitungTotal());
            System.out.println("Struk berhasil disimpan.");
        } catch (Exception e) {
            System.out.println("Gagal menyimpan struk.");
        }
    }
}
