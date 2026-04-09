package com.example.calculadoraimc;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CicloVida";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "MainActivity -> entrei em onCreate");
        setTitle("Calculadora IMC");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity -> entrei em onResume");
        Button Botao_Relatorio = (Button) findViewById(R.id.botao_relatorio);

        Botao_Relatorio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText Nome = (EditText) findViewById(R.id.nome);
                EditText Idade = (EditText) findViewById(R.id.idade);
                EditText Peso = (EditText) findViewById(R.id.peso);
                EditText Altura = (EditText) findViewById(R.id.altura);

                String Nome_text = Nome.getText().toString();
                int Idade_text = Integer.parseInt(Idade.getText().toString());
                double Peso_text = Double.parseDouble(Peso.getText().toString());
                double Altura_text = Double.parseDouble(Altura.getText().toString());


                Pessoa pessoa = new Pessoa(Nome_text, Idade_text, Peso_text, Altura_text);
                Intent it = new Intent(MainActivity.this, Relatorio_Nutricional.class);
                it.putExtra("Pessoa", pessoa);
                startActivity(it);
            }
        });

    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "MainActivity -> entrei em onStart");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "MainActivity -> entrei em onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "MainActivity -> entrei em onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "MainActivity -> entrei em onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MainActivity -> entrei em onDestroy");
    }
}