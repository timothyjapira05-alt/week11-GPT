class SepedaListrik extends Kendaraan {

    SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println("Sepeda listrik melaju dengan tenaga baterai.");
    }

    void info() {
        System.out.println("Jenis: Sepeda Listrik");
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas);
    }
}