class BusKampus extends Kendaraan {

    BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println("Bus kampus berjalan mengelilingi area kampus.");
    }

    void info() {
        System.out.println("Jenis: Bus Kampus");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas);
    }
}