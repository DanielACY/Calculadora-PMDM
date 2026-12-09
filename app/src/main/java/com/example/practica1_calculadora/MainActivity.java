package com.example.practica1_calculadora;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private double primerNumero = 0;
    private String operador = "";
    private boolean limpiarPantalla = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // Listener común para todos los botones numéricos
        View.OnClickListener listenerNumeros = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                escribirNumero(b.getText().toString());
            }
        };

        findViewById(R.id.btn0).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn1).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn2).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn3).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn4).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn5).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn6).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn7).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn8).setOnClickListener(listenerNumeros);
        findViewById(R.id.btn9).setOnClickListener(listenerNumeros);

        // Listener común para operadores
        View.OnClickListener listenerOperadores = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                seleccionarOperador(b.getText().toString());
            }
        };

        findViewById(R.id.btnSum).setOnClickListener(listenerOperadores);
        findViewById(R.id.btnRes).setOnClickListener(listenerOperadores);
        findViewById(R.id.btnMul).setOnClickListener(listenerOperadores);
        findViewById(R.id.btnDiv).setOnClickListener(listenerOperadores);

        // Botón coma decimal
        findViewById(R.id.btnComa).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String actual = tvDisplay.getText().toString();
                if (limpiarPantalla) {
                    tvDisplay.setText("0.");
                    limpiarPantalla = false;
                } else if (!actual.contains(".")) {
                    tvDisplay.setText(actual + ".");
                }
            }
        });

        // Botón AC: reinicia todo a 0
        findViewById(R.id.btnAC).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvDisplay.setText("0");
                primerNumero = 0;
                operador = "";
                limpiarPantalla = false;
            }
        });

        // Botón C: borra el último dígito
        findViewById(R.id.btnC).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String actual = tvDisplay.getText().toString();
                if (actual.length() > 1) {
                    tvDisplay.setText(actual.substring(0, actual.length() - 1));
                } else {
                    tvDisplay.setText("0");
                }
            }
        });

        // Botón Igual (=)
        findViewById(R.id.btnIgual).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular();
            }
        });
    }

    private void escribirNumero(String digito) {
        String actual = tvDisplay.getText().toString();

        // Evita ceros a la izquierda (ej. "05") o limpia tras pulsar operador/=
        if (actual.equals("0") || limpiarPantalla) {
            tvDisplay.setText(digito);
            limpiarPantalla = false;
        } else {
            tvDisplay.setText(actual + digito);
        }
    }

    private void seleccionarOperador(String op) {
        primerNumero = Double.parseDouble(tvDisplay.getText().toString());
        operador = op;
        limpiarPantalla = true;
    }

    private void calcular() {
        if (operador.isEmpty()) return;

        double segundoNumero = Double.parseDouble(tvDisplay.getText().toString());
        double resultado = 0;

        switch (operador) {
            case "+":
                resultado = primerNumero + segundoNumero;
                break;
            case "-":
                resultado = primerNumero - segundoNumero;
                break;
            case "*":
                resultado = primerNumero * segundoNumero;
                break;
            case "/":
                if (segundoNumero == 0) {
                    tvDisplay.setText("Error");
                    operador = "";
                    limpiarPantalla = true;
                    return;
                }
                resultado = primerNumero / segundoNumero;
                break;
        }

        // Si el resultado no tiene decimales, lo mostramos como entero
        if (resultado == (long) resultado) {
            tvDisplay.setText(String.valueOf((long) resultado));
        } else {
            tvDisplay.setText(String.valueOf(resultado));
        }

        operador = "";
        limpiarPantalla = true;
    }
}