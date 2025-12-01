import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        int pilih;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Item Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Hitung Total");
            System.out.println("5. Simpan Menu ke File");
            System.out.println("6. Load Menu dari File");
            System.out.println("7. Simpan Struk");
            System.out.println("8. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> tambahItem(menu, sc);
                case 2 -> menu.tampilkanMenu();
                case 3 -> buatPesanan(menu, pesanan, sc);
                case 4 -> {
                    System.out.println("Total Bayar: Rp " + pesanan.hitungTotal());
                }
                case 5 -> menu.saveToFile("menu.txt");
                case 6 -> menu.loadFromFile("menu.txt");
                case 7 -> pesanan.simpanStruk("struk.txt");
                case 8 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid.");
            }

        } while (pilih != 8);
    }

    static void tambahItem(Menu menu, Scanner sc) {
        System.out.println("Tambah:");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih: ");
        int p = sc.nextInt();
        sc.nextLine();

        System.out.print("Nama: ");
        String nama = sc.nextLine();

        if (p == 3) {
            System.out.print("Diskon (%): ");
            double d = sc.nextDouble();
            sc.nextLine();
            menu.tambahMenu(new Diskon(nama, d));
            return;
        }

        System.out.print("Harga: ");
        double harga = sc.nextDouble();
        sc.nextLine();

        if (p == 1) {
            menu.tambahMenu(new Makanan(nama, harga, "Umum"));
        } else if (p == 2) {
            menu.tambahMenu(new Minuman(nama, harga, "Umum"));
        }
    }

    static void buatPesanan(Menu menu, Pesanan pesanan, Scanner sc) {
        System.out.print("Masukkan nama item: ");
        String nama = sc.nextLine();

        try {
            MenuItem item = menu.getItem(nama);
            pesanan.tambahPesanan(item);
            System.out.println("Item ditambahkan ke pesanan.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
