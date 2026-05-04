class MobilOperasional extends Kendaraan {

    MobilOperasional(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println("Mobil operasional digunakan untuk kegiatan kampus.");
    }

    void info() {
        System.out.println("Jenis: Mobil Operasional");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas);
    }
}