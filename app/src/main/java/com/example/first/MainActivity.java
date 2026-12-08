package com.example.first;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText firstNumber, secondNumber;
    TextView output;
    Button addition, substraction, multiply, division;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstNumber=findViewById(R.id.firstNumber);
        secondNumber=findViewById(R.id.secondNumber);
        addition=findViewById(R.id.addition);
        substraction=findViewById(R.id.substraction);

        addition.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Double n1=Double.parseDouble(firstNumber.getText().toString());
                Double n2=Double.parseDouble(secondNumber.getText().toString());
                Double sum=n1+n2;
                String c=String.valueOf(sum);
                output.setText(c);
            }
        });
        substraction.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Double n1=Double.parseDouble(firstNumber.getText().toString());
                Double n2=Double.parseDouble(secondNumber.getText().toString());
                Double sub=n1-n2;
                String c=String.valueOf(sub);
                output.setText(c);
            }
        });

        division.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Double n1=Double.parseDouble(firstNumber.getText().toString());
                Double n2=Double.parseDouble(secondNumber.getText().toString());
                Double sub=n1/n2;
                String c=String.valueOf(sub);
                output.setText(c);
            }
        });

        multiply.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Double n1=Double.parseDouble(firstNumber.getText().toString());
                Double n2=Double.parseDouble(secondNumber.getText().toString());
                Double sub=n1*n2;
                String c=String.valueOf(sub);
                output.setText(c);
            }
        });
    }
}