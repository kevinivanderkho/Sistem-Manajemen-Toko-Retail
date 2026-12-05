package tokoretail;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Produk> daftarProduk = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

        int pilihan;

        do {
            System.out.println("\n===== SISTEM MANAJEMEN TOKO RETAIL =====");
            System.out.println("1. Manajemen Produk");
            System.out.println("2. Pemrosesan Transaksi");
            System.out.println("3. Laporan dan Analitik");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {
            case 1:
                System.out.println("\n===== MANAJEMEN PRODUK =====");
                System.out.println("1. Tambah Produk");
                System.out.println("2. Lihat Daftar Produk");
                System.out.println("3. Cari Produk");
                System.out.println("4. Update Stok Produk");
                System.out.print("Pilih menu: ");

                int menuProduk = input.nextInt();
                input.nextLine();

                if (menuProduk == 1) {
                    System.out.print("ID Produk: ");
                    String id = input.nextLine();

                    System.out.print("Nama Produk: ");
                    String nama = input.nextLine();

                    System.out.print("Kategori: ");
                    String kategori = input.nextLine();

                    System.out.print("Harga: ");
                    double harga = input.nextDouble();

                    System.out.print("Stok: ");
                    int stok = input.nextInt();

                    Produk produkBaru = new Produk(id, nama, kategori, harga, stok);
                    daftarProduk.add(produkBaru);

                    System.out.println("Produk berhasil ditambahkan!");
                } else if (menuProduk == 2) {
                    for (Produk produk : daftarProduk) {
                        System.out.println(produk);
                    }
                } else if (menuProduk == 3) {
                    System.out.print("Masukkan nama atau kategori produk: ");
                    String kataKunci = input.nextLine();

                    boolean ditemukan = false;

                    for (Produk produk : daftarProduk) {
                        if (produk.getNama().equalsIgnoreCase(kataKunci)
                                || produk.getKategori().equalsIgnoreCase(kataKunci)) {
                            System.out.println(produk);
                            ditemukan = true;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Produk tidak ditemukan.");
                    }
                } else if (menuProduk == 4) {
                    System.out.print("Masukkan ID Produk: ");
                    String idCari = input.next();

                    boolean ditemukan = false;

                    for (Produk produk : daftarProduk) {
                        if (produk.getId().equalsIgnoreCase(idCari)) {
                            System.out.print("Masukkan stok baru: ");
                            int stokBaru = input.nextInt();

                            produk.setStok(stokBaru);

                            System.out.println("Stok produk berhasil diperbarui!");
                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Produk tidak ditemukan.");
                    }

                } else {
                    System.out.println("Pilihan tidak tersedia.");
                }
                break; 	
            case 2:
                System.out.println("\n===== PEMROSESAN TRANSAKSI =====");

                if (daftarProduk.isEmpty()) {
                    System.out.println("Belum ada produk yang tersedia.");
                    break;
                }

                input.nextLine();

                System.out.print("Masukkan ID Transaksi: ");
                String idTransaksi = input.nextLine();

                Transaksi transaksi = new Transaksi(idTransaksi);

                String tambahLagi;

                do {
                    System.out.println("\n===== DAFTAR PRODUK =====");

                    for (Produk produk : daftarProduk) {
                        System.out.println(produk);
                    }

                    System.out.print("Masukkan ID Produk yang dibeli: ");
                    String idProduk = input.nextLine();

                    Produk produkDipilih = null;

                    for (Produk produk : daftarProduk) {
                        if (produk.getId().equalsIgnoreCase(idProduk)) {
                            produkDipilih = produk;
                            break;
                        }
                    }

                    if (produkDipilih != null) {
                        System.out.print("Masukkan jumlah pembelian: ");
                        int jumlah = input.nextInt();
                        input.nextLine();

                        transaksi.tambahProduk(produkDipilih, jumlah);
                    } else {
                        System.out.println("Produk tidak ditemukan.");
                    }

                    System.out.print("Tambah produk lain? (y/n): ");
                    tambahLagi = input.nextLine();

                } while (tambahLagi.equalsIgnoreCase("y"));

                if (transaksi.getTotalHarga() > 0) {
                    System.out.println("\nPilih Metode Pembayaran:");
                    System.out.println("1. Tunai");
                    System.out.println("2. Transfer");
                    System.out.print("Pilihan: ");

                    int pembayaran = input.nextInt();
                    input.nextLine();

                    if (pembayaran == 1) {
                        transaksi.setMetodePembayaran("Tunai");
                    } else if (pembayaran == 2) {
                        transaksi.setMetodePembayaran("Transfer");
                    } else {
                        transaksi.setMetodePembayaran("Tidak valid");
                    }

                    transaksi.tampilkanStruk();
                    daftarTransaksi.add(transaksi);
                }

                break;

            case 3:
                System.out.println("\n===== LAPORAN PENJUALAN HARIAN =====");

                double totalPendapatan = 0;
                int jumlahTransaksi = 0;

                for (Transaksi t : daftarTransaksi) {
                    if (t.getTanggalTransaksi().equals(java.time.LocalDate.now())) {
                        totalPendapatan += t.getTotalBayar();
                        jumlahTransaksi++;
                    }
                }

                System.out.println("Tanggal: " + java.time.LocalDate.now());
                System.out.println("Jumlah Transaksi: " + jumlahTransaksi);
                System.out.println("Total Pendapatan: Rp" + totalPendapatan);

                System.out.println("\n===== PRODUK DENGAN STOK RENDAH =====");

                boolean adaStokRendah = false;

                for (Produk produk : daftarProduk) {
                    if (produk.getStok() < 10) {
                        System.out.println(produk);
                        adaStokRendah = true;
                    }
                }

                if (!adaStokRendah) {
                    System.out.println("Tidak ada produk dengan stok rendah.");
                }

                System.out.println("\n===== TOP 3 PRODUK TERLARIS =====");

                HashMap<String, Integer> jumlahTerjual = new HashMap<>();

                for (Transaksi t : daftarTransaksi) {
                    for (int i = 0; i < t.getDaftarProduk().size(); i++) {
                        Produk produk = t.getDaftarProduk().get(i);
                        int jumlah = t.getJumlahProduk().get(i);

                        jumlahTerjual.put(
                            produk.getId(),
                            jumlahTerjual.getOrDefault(produk.getId(), 0) + jumlah
                        );
                    }
                }

                ArrayList<Produk> urutanProduk = new ArrayList<>(daftarProduk);

                Collections.sort(urutanProduk, (p1, p2) ->
                    Integer.compare(
                        jumlahTerjual.getOrDefault(p2.getId(), 0),
                        jumlahTerjual.getOrDefault(p1.getId(), 0)
                    )
                );

                int batas = Math.min(3, urutanProduk.size());

                for (int i = 0; i < batas; i++) {
                    Produk produk = urutanProduk.get(i);
                    int jumlah = jumlahTerjual.getOrDefault(produk.getId(), 0);

                    if (jumlah > 0) {
                        System.out.println(
                            (i + 1) + ". " + produk.getNama()
                            + " - Terjual: " + jumlah + " unit"
                        );
                    }
                }
                break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}