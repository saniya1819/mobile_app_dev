package com.example.basiccalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.basiccalculator.R;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView output;
    Button add, sub, mul, div, clear, history;
    ArrayList<String> historyList = new ArrayList<>();

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            num1=findViewById(R.id.firstNumber);
            num2=findViewById(R.id.secondNumber);
            add=findViewById(R.id.addition);
            sub=findViewById(R.id.substraction);
            div=findViewById(R.id.division);
            mul=findViewById(R.id.multiply);
            output=findViewById(R.id.output);
            clear=findViewById(R.id.clear);
            history=findViewById(R.id.history);

            add.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    Double n1=Double.parseDouble(num1.getText().toString());
                    Double n2=Double.parseDouble(num2.getText().toString());
                    Double sum=n1+n2;
                    String c=String.valueOf(sum);
                    output.setText(c);

                    historyList.add(n1 + " + " + n2 + " = " + sum);
                }
            });
            sub.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    Double n1=Double.parseDouble(num1.getText().toString());
                    Double n2=Double.parseDouble(num2.getText().toString());
                    Double sub=n1-n2;
                    String c=String.valueOf(sub);
                    output.setText(c);
                    historyList.add(n1 + " - " + n2 + " = " + sub);
                }
            });

            div.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    Double n1=Double.parseDouble(num1.getText().toString());
                    Double n2=Double.parseDouble(num2.getText().toString());
                    if(n2==0){
                        System.out.print("Denominator cannot be zero");
                    }
                    else {
                        Double div = n1 / n2;
                        String c = String.valueOf(sub);
                        output.setText(c);

                        historyList.add(n1 + " / " + n2 + " = " + div);
                    }
                }
            });

            mul.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    Double n1=Double.parseDouble(num1.getText().toString());
                    Double n2=Double.parseDouble(num2.getText().toString());
                    Double mul=n1*n2;
                    String c=String.valueOf(sub);
                    output.setText(c);
                    historyList.add(n1 + " * " + n2 + " = " + mul);
                }
            });

            clear.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    num1.setText("");
                    num2.setText("");
                    output.setText("");
                }
            });

            history.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (historyList.isEmpty()) {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("History")
                                .setMessage("No calculations yet!")
                                .setPositiveButton("OK", null)
                                .show();
                    } else {
                        StringBuilder allHistory = new StringBuilder();
                        for (String item : historyList) {
                            allHistory.append(item).append("\n");
                        }
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Calculation History")
                                .setMessage(allHistory.toString())
                                .setPositiveButton("Close", null)
                                .show();
                    }
                }
            });
        }
    }