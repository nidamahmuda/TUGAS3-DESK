import java.util.*;
import java.io.*;

public class Menu {
    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public MenuItem getItem(String nama) throws Exception {
        for (MenuItem m : daftarMenu) {
            if (m.getNama().equalsIgnoreCase(nama))
                return m;
        }
        throw new Exception("Item menu tidak ditemukan!");
    }

    public void tampilkanMenu() {
        System.out.println("\n=== MENU RESTORAN ===");
        for (MenuItem m : daftarMenu) {
            m.tampilMenu();
        }
    }

    // Simpan menu ke file
    public void saveToFile(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (MenuItem m : daftarMenu) {
                pw.println(m.getKategori() + ";" + m.getNama() + ";" + m.getHarga());
            }
            System.out.println("Menu berhasil disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu.");
        }
    }

    // Load menu dari file
    public void loadFromFile(String fileName) {
        try (Scanner sc = new Scanner(new File(fileName))) {
            daftarMenu.clear();
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(";");
                String kategori = data[0];
                String nama = data[1];
                double harga = Double.parseDouble(data[2]);

                if (kategori.equals("Makanan"))
                    tambahMenu(new Makanan(nama, harga, "Umum"));
                else if (kategori.equals("Minuman"))
                    tambahMenu(new Minuman(nama, harga, "Umum"));
            }
            System.out.println("Menu berhasil dimuat dari file.");
        } catch (Exception e) {
            System.out.println("Gagal memuat file menu.");
        }
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }
}
