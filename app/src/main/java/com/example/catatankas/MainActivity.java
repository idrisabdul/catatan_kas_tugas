package com.example.catatankas;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private final List<Transaksi> daftarTransaksi = new ArrayList<>();
    private TransaksiAdapter adapter;
    private TextView tvSaldo;

    private final ActivityResultLauncher<Intent> inputLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    String ket = data.getStringExtra(InputTransaksiActivity.EXTRA_KETERANGAN);
                    if (ket == null) {
                        ket = "";
                    }
                    long nom = data.getLongExtra(InputTransaksiActivity.EXTRA_NOMINAL, 0L);
                    boolean masuk = data.getBooleanExtra(InputTransaksiActivity.EXTRA_IS_PEMASUKAN, true);

                    daftarTransaksi.add(0, new Transaksi(ket, nom, masuk));
                    adapter.notifyItemInserted(0);
                    perbaruiSaldo();
                    Log.d(TAG, "Data diterima: " + ket + " | " + nom);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSaldo = findViewById(R.id.tvSaldo);
        Button btnTambah = findViewById(R.id.btnTambah);
        RecyclerView rvTransaksi = findViewById(R.id.rvTransaksi);

        adapter = new TransaksiAdapter(daftarTransaksi);
        rvTransaksi.setLayoutManager(new LinearLayoutManager(this));
        rvTransaksi.setAdapter(adapter);

        perbaruiSaldo();

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputTransaksiActivity.class);
            inputLauncher.launch(intent);
        });
    }

    private void perbaruiSaldo() {
        long saldo = KalkulatorKas.hitungSaldo(daftarTransaksi);
        NumberFormat formatRp = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        tvSaldo.setText("Saldo: " + formatRp.format(saldo));
    }
}
