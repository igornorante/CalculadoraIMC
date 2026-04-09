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

public class Relatorio_Nutricional extends AppCompatActivity {

    private static final String TAG = "CicloVida";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onCreate");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_relatorio_nutricional);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onResume");
        Intent it = getIntent();
        Pessoa pessoa = (Pessoa) it.getSerializableExtra("Pessoa");
        if(pessoa == null){
            return;
        }
        EditText Nome = (EditText) findViewById(R.id.nome_obtido);
        EditText Idade = (EditText) findViewById(R.id.idade_obtido);
        EditText Peso = (EditText) findViewById(R.id.peso_obtido);
        EditText Altura = (EditText) findViewById(R.id.Altura_obtido);

        Nome.setText(pessoa.getNome());
        Idade.setText(String.valueOf(pessoa.getIdade()) + " anos");
        Peso.setText(String.valueOf(pessoa.getPeso()) + " kg");
        Altura.setText(String.valueOf(pessoa.getAltura()) + " m");


        EditText IMC = (EditText) findViewById(R.id.IMC_obtido);
        IMC.setText(pessoa.CalculaIMC()+ " kg/m²");
        EditText Classificacao = (EditText) findViewById(R.id.Classificacao_obtido);
        Classificacao.setText(classificaIMC(pessoa.CalculaIMC()));


        Button botao_voltar = (Button) findViewById(R.id.botao_voltar);

        botao_voltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it1 = new Intent(Relatorio_Nutricional.this, MainActivity.class);
                it1.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(it1);
                finish();
            }
        });
    }

    public String classificaIMC(double IMC){
        if(IMC < 18.5){
            return "Abaixo do peso";
        }
        else if(IMC >= 18.5 && IMC <= 24.9){
            return "Saudável";
        }
        else if(IMC >= 25 && IMC <= 29.9){
            return "Sobrepeso";
        }
        else if(IMC >= 30 && IMC <= 34.9){
            return "Obesidade Grau I";
        }
        else if(IMC >= 35 && IMC <= 39.9){
            return "Obesidade Grau II (severa)";
        }
        else{
            return "Obesidade Grau III (mórbida)";
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onStart");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Relatorio_Nutricional -> entrei em onDestroy");
    }
}