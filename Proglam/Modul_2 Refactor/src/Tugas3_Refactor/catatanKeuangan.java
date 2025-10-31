package Tugas3_Refactor;

class catatanKeuangan {
    private String deskripsi;
    private double jumlah;

    public catatanKeuangan(String deskripsi, double jumlah) {
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public double getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        String tipe = jumlah >= 0 ? "Pemasukan" : "Pengeluaran";
        return String.format("[%s] %s : Rp %.2f", tipe, deskripsi, jumlah);
    }
}
