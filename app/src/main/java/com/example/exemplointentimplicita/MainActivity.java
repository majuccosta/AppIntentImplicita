package com.example.exemplointentimplicita;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edtUrl, edtTelefone;
    Button btnAbrirNavegador, btnFazerLigacao;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    edtUrl = findViewById(R.id.txtUrl);
    edtTelefone = findViewById(R.id.txtTelefone);

    btnAbrirNavegador=findViewById(R.id.cmdAbrirNavegador);
    btnFazerLigacao = findViewById(R.id.cmdLigar);

    btnAbrirNavegador.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v) {
            Intent intencao = new Intent(Intent.ACTION_VIEW, Uri.parse(edtUrl.getText().toString()));
            startActivity(intencao);
        }
        });

    btnFazerLigacao.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intencaoLigar = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel",edtTelefone.getText().toString(),null));
                startActivity(intencaoLigar);
            }
        });

    }

}