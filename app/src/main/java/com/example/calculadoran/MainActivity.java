package com.example.calculadoran;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainActivity extends AppCompatActivity {
    public Button b0;
    public Button b1;
    public Button b2;
    public Button b3;
    public Button b4;
    public Button b5;
    public Button b6;
    public Button b7;
    public Button b8;
    public Button b9;
    public Button plus;
    public Button less;
    public Button mult;
    public Button equaty;
    public Button virg;
    public Button div;
    public Button ac;
    public boolean tem_virgula;
    public boolean tem_caractere;
    public TextView valor;
    public String novo_Valor="0";
    public String valor_guardado="0";
    public int var_de_cont=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        b0=findViewById(R.id.b0);
        b1=findViewById(R.id.b1);
        b2=findViewById(R.id.b2);
        b3=findViewById(R.id.virgula);
        b4=findViewById(R.id.b4);
        b5=findViewById(R.id.b5);
        b6=findViewById(R.id.b6);
        b7=findViewById(R.id.b7);
        b8=findViewById(R.id.b8);
        b9=findViewById(R.id.b9);
        ac = findViewById(R.id.ac);
        plus = findViewById(R.id.plus);
        less = findViewById(R.id.less);
        mult= findViewById(R.id.mult);
        equaty = findViewById(R.id.equity);
        valor = findViewById(R.id.valor);
        virg = findViewById(R.id.virgula);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void virg(View v){
        int posicao = 0;
        String atual = valor.getText().toString();


        for (int i = atual.length() - 1; i >= 0; i--) {
            if (atual.charAt(i) == '+' || atual.charAt(i) == '-' ||
                    atual.charAt(i) == '*' || atual.charAt(i) == '/') {
                posicao = i + 1;
                break;
            }
        }


        if (posicao < atual.length()) {
            novo_Valor = atual.substring(posicao);
        } else {
            novo_Valor = "";
        }


        tem_virgula = false;
        for (int i = 0; i < novo_Valor.length(); i++) {
            if (novo_Valor.charAt(i) == '.') {
                tem_virgula = true;
                break;
            }
        }


        if (!tem_virgula) {
            if (novo_Valor.isEmpty()) {
                novo_Valor = "0.";
                valor.setText(atual + "0.");
            } else {
                novo_Valor += ".";
                valor.setText(atual + ".");
            }
        }

        tem_virgula = false;
    }


    public void bot0(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "0";
        }
        else {
            novo_Valor = novo_Valor+"0";
        }
        valor.setText(novo_Valor);
    }
    public void bot1(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "1";
        }
        else {
            novo_Valor = novo_Valor+"1";
        }
        valor.setText(novo_Valor);
    }
    public void bot2(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "2";
        }
        else {
            novo_Valor = novo_Valor+"2";
        }
        valor.setText(novo_Valor);
    }
    public void bot3(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "3";
        }
        else {
            novo_Valor = novo_Valor+"3";
        }
        valor.setText(novo_Valor);
    }
    public void bot4(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "4";
        }
        else {
            novo_Valor = novo_Valor+"4";
        }
        valor.setText(novo_Valor);
    }
    public void bot5(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "5";
        }
        else {
            novo_Valor = novo_Valor+"5";
        }
        valor.setText(novo_Valor);
    }
    public void bot6(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "6";
        }
        else {
            novo_Valor = novo_Valor+"6";
        }
        valor.setText(novo_Valor);
    }
    public void bot7(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "7";
        }
        else {
            novo_Valor = novo_Valor+"7";
        }
        valor.setText(novo_Valor);
    }
    public void bot8(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "8";
        }
        else {
            novo_Valor = novo_Valor+"8";
        }
        valor.setText(novo_Valor);
    }
    public void bot9(View v){
        novo_Valor= valor.getText().toString();
        if(novo_Valor.equals("0")){
            novo_Valor= "9";
        }
        else {
            novo_Valor = novo_Valor+"9";
        }
        valor.setText(novo_Valor);
    }
    public void apagar(View v){
        valor.setText("0");
        valor_guardado="0";
        novo_Valor="0";
    }
    public void somar(View v){
        valor_guardado= valor.getText().toString();
        novo_Valor="0";
        for(int i = valor.length()-1;i>0;i--){
            if (valor.getText().charAt(i)=='+'||valor.getText().charAt(i)=='-'||valor.getText().charAt(i)=='*'||valor.getText().charAt(i)=='/'){
                tem_caractere=true;
            }
        }
        if (tem_caractere==false){
            valor.setText(valor.getText().toString()+"+" );
        }
        tem_caractere=false;
        var_de_cont=1;
    }
    public void subtrair(View v){
        valor_guardado= valor.getText().toString();
        novo_Valor="0";
        for(int i = valor.length()-1;i>0;i--){
            if (valor.getText().charAt(i)=='+'||valor.getText().charAt(i)=='-'||valor.getText().charAt(i)=='*'||valor.getText().charAt(i)=='/'){
                tem_caractere=true;
            }
        }
        if (tem_caractere==false){
            valor.setText(valor.getText().toString()+"-" );
        }
        tem_caractere=false;
        var_de_cont=2;
    }
    public void multiplicar(View v){
        valor_guardado= valor.getText().toString();
        novo_Valor="0";
        for(int i = valor.length()-1;i>0;i--){
            if (valor.getText().charAt(i)=='+'||valor.getText().charAt(i)=='-'||valor.getText().charAt(i)=='*'||valor.getText().charAt(i)=='/'){
                tem_caractere=true;
            }
        }
        if (tem_caractere==false){
            valor.setText(valor.getText().toString()+"*" );
        }
        tem_caractere=false;
        var_de_cont=3;
    }
    public void div(View v){
        valor_guardado= valor.getText().toString();
        novo_Valor="0";
        for(int i = valor.length()-1;i>0;i--){
            if (valor.getText().charAt(i)=='+'||valor.getText().charAt(i)=='-'||valor.getText().charAt(i)=='*'||valor.getText().charAt(i)=='/'){
                tem_caractere=true;
            }
        }
        if (tem_caractere==false){
            valor.setText(valor.getText().toString()+"/" );
        }
        tem_caractere=false;
        var_de_cont=4;
    }
    public void igual(View v) {
        int posicao = -1;
        for (int i = valor.length() -1; i > 0; i--) {
            if (valor.getText().charAt(i) == '+' || valor.getText().charAt(i) == '-' || valor.getText().charAt(i) == '*' || valor.getText().charAt(i) == '/') {
                posicao = i;
                break;
            }
        }

        novo_Valor= novo_Valor.substring(posicao+1);
        if(novo_Valor.isEmpty() || novo_Valor.endsWith(".")){
            novo_Valor = "0";
        }
        BigDecimal bd1 = new BigDecimal(valor_guardado);
        BigDecimal bd2 = new BigDecimal(novo_Valor);
        switch (var_de_cont) {
            case 0:
            break;
            case 1:
                valor.setText((bd1.add(bd2)).toString());
                break;
            case 2:
                valor.setText((bd1.subtract(bd2)).toString());
                break;
            case 3:
                valor.setText((bd1.multiply(bd2)).toString());
                break;
            case 4:
                if (bd2.compareTo(BigDecimal.ZERO) == 0) {
                    valor.setText("Erro");
                    break;
                } else {
                    valor.setText((bd1.divide(bd2, 4, RoundingMode.HALF_EVEN)).toString());
                    break;
                }


        }
        var_de_cont = 0;
    }
}