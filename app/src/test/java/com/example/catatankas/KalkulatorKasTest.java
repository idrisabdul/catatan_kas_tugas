package com.example.catatankas;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class KalkulatorKasTest {

    @Test
    public void hitungSaldo_menghitungPemasukanDanPengeluaranDenganBenar() {
        List<Transaksi> data = Arrays.asList(
                new Transaksi("Gaji", 100000L, true),
                new Transaksi("Kopi", 20000L, false)
        );
        assertEquals(80000L, KalkulatorKas.hitungSaldo(data));
    }

    @Test
    public void validasiInput_menolakNominalKosongAtauNol() {
        assertNotNull(KalkulatorKas.validasiInput("Beli buku", "0"));
        assertNotNull(KalkulatorKas.validasiInput("", "10000"));
        assertNull(KalkulatorKas.validasiInput("Beli buku", "15000"));
    }
}
