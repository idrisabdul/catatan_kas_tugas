package com.example.catatankas;

public class Transaksi {
    private final String keterangan;
    private final long nominal;
    private final boolean pemasukan;

    public Transaksi(String keterangan, long nominal, boolean pemasukan) {
        this.keterangan = keterangan;
        this.nominal = nominal;
        this.pemasukan = pemasukan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public long getNominal() {
        return nominal;
    }

    public boolean isPemasukan() {
        return pemasukan;
    }
}
