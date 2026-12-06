package com.example.catatankas;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputTransaksiActivity extends AppCompatActivity {

    public static final String EXTRA_KETERANGAN = "extra_keterangan";
    public static final String EXTRA_NOMINAL = "extra_nominal";
    public static final String EXTRA_IS_PEMASUKAN = "extra_is_pemasukan";
    private static final String TAG = "InputTransaksiActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_transaksi);

        EditText etKeterangan = findViewById(R.id.etKeterangan);
        EditText etNominal = findViewById(R.id.etNominal);
        RadioButton rbMasuk = findViewById(R.id.rbMasuk);
        Button btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {
            String ket = etKeterangan.getText().toString().trim();
            String nomStr = etNominal.getText().toString().trim();
            String errorMsg = KalkulatorKas.validasiInput(ket, nomStr);

            if (errorMsg != null) {
                Toast.makeText(this, errorMsg, Toast.LENGTH_SHORT).show();
                Log.w(TAG, "Validasi gagal: " + errorMsg);
                return;
            }

            long nominal = Long.parseLong(nomStr);
            boolean isMasuk = rbMasuk.isChecked();

            Intent hasilIntent = new Intent();
            hasilIntent.putExtra(EXTRA_KETERANGAN, ket);
            hasilIntent.putExtra(EXTRA_NOMINAL, nominal);
            hasilIntent.putExtra(EXTRA_IS_PEMASUKAN, isMasuk);

            setResult(Activity.RESULT_OK, hasilIntent);
            Log.d(TAG, "Transaksi dikirim balik: " + ket + " (" + nominal + ", masuk=" + isMasuk + ")");
            finish();
        });
    }
}
