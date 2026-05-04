public class Main {
    public static void main(String[] args) {

        Kendaraan[] daftarKendaraan = new Kendaraan[4];

        daftarKendaraan[0] = new BusKampus("Bus Kampus A", 40);
        daftarKendaraan[1] = new MobilOperasional("Mobil Operasional 1", 5);
        daftarKendaraan[2] = new SepedaListrik("Sepeda Listrik 1", 2);

        // Anonymous Class
        daftarKendaraan[3] = new Kendaraan("Skuter Kampus", 1) {
            void bergerak() {
                System.out.println("Skuter kampus bergerak dengan lincah.");
            }

            void info() {
                System.out.println("Jenis: Skuter Kampus (Anonymous)");
                System.out.println("Nama: " + nama);
                System.out.println("Kapasitas: " + kapasitas);
            }
        };

        System.out.println("=== Data Kendaraan Kampus ===");

        for (Kendaraan k : daftarKendaraan) {
            k.info();
            k.bergerak();
            System.out.println("----------------------");
        }
    }
}