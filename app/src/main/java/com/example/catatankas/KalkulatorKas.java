package com.example.catatankas;

import java.util.List;

public final class KalkulatorKas {

    private KalkulatorKas() {
    }

    public static long hitungSaldo(List<Transaksi> daftar) {
        long saldo = 0L;
        for (Transaksi item : daftar) {
            if (item.isPemasukan()) {
                saldo += item.getNominal();
            } else {
                saldo -= item.getNominal();
            }
        }
        return saldo;
    }

    public static String validasiInput(String keterangan, String nominalStr) {
        if (keterangan == null || keterangan.trim().isEmpty()) {
            return "Keterangan tidak boleh kosong";
        }
        if (nominalStr == null || nominalStr.trim().isEmpty()) {
            return "Nominal harus berupa angka lebih dari 0";
        }
        try {
            long nominal = Long.parseLong(nominalStr.trim());
            if (nominal <= 0L) {
                return "Nominal harus berupa angka lebih dari 0";
            }
        } catch (NumberFormatException e) {
            return "Nominal harus berupa angka lebih dari 0";
        }
        return null;
    }
}
