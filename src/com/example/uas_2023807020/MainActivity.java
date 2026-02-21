package com.example.uas_2023807020;

import android.app.Activity;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends Activity {

    EditText txtTicket, txtNama, txtBiaya;
    RadioGroup rgTujuan;
    Button btnCalculate, btnSave;

    DatabaseHelper dbHelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen
        btnSave = (Button) findViewById(R.id.btnSave);
        btnCalculate = (Button) findViewById(R.id.btnCalculate);

        txtTicket = (EditText) findViewById(R.id.etNoTicket);
        txtNama   = (EditText) findViewById(R.id.etNamaPenumpang);
        txtBiaya  = (EditText) findViewById(R.id.etBiaya);

        rgTujuan = (RadioGroup) findViewById(R.id.rgTujuan);

        dbHelper = new DatabaseHelper(this);
        db = dbHelper.getWritableDatabase();

        // BUTTON CALCULATE
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selected = rgTujuan.getCheckedRadioButtonId();
                double biaya = 0;

                if (selected == R.id.rbLampung) {
                    biaya = 275000 + (275000 * 0.10);
                } else if (selected == R.id.rbPalembang) {
                    biaya = 705000 + (705000 * 0.11);
                } else if (selected == R.id.rbMedan) {
                    biaya = 1200000 + (1200000 * 0.12);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Tujuan Perjalanan Belum di Pilih",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                txtBiaya.setText(String.valueOf(biaya));
            }
        });

        // BUTTON SAVE
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String ticket = txtTicket.getText().toString();
                String nama   = txtNama.getText().toString();
                String biaya  = txtBiaya.getText().toString();

                int selected = rgTujuan.getCheckedRadioButtonId();
                String tujuan = "";

                if (selected == R.id.rbLampung) tujuan = "Lampung";
                else if (selected == R.id.rbPalembang) tujuan = "Palembang";
                else if (selected == R.id.rbMedan) tujuan = "Medan";

                ContentValues cv = new ContentValues();
                cv.put("ticket", ticket);
                cv.put("nama", nama);
                cv.put("tujuan", tujuan);
                cv.put("biaya", biaya);

                db.insert(DatabaseHelper.TABLE_NAME, null, cv);

                Toast.makeText(MainActivity.this,
                        "Data berhasil disimpan",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}