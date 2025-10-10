package com.example.lr2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumberDecimal, editTextNumberDecimal2;
    private TextView operatorTextView, resultTextView;
    private Button plusButton, minusButton, multiplyButton, divideButton, clearButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextNumberDecimal = findViewById(R.id.editTextNumberDecimal);
        editTextNumberDecimal2 = findViewById(R.id.editTextNumberDecimal2);
        operatorTextView = findViewById(R.id.operatorTextView);
        resultTextView = findViewById(R.id.resultTextView);
        plusButton = findViewById(R.id.plusButton);
        minusButton = findViewById(R.id.minusButton);
        multiplyButton = findViewById(R.id.multiplyButton);
        divideButton = findViewById(R.id.divideButton);
        clearButton = findViewById(R.id.clearButton);

        plusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                operatorTextView.setText("+");
                calculateResults();
            }
        });

        minusButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                operatorTextView.setText("-");
                calculateResults();
            }
        });

        multiplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                operatorTextView.setText("*");
                calculateResults();
            }
        });

        divideButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                operatorTextView.setText("/");
                calculateResults();
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextNumberDecimal.setText("");
                editTextNumberDecimal2.setText("");
                operatorTextView.setText("+");
                resultTextView.setText("");
                editTextNumberDecimal.requestFocus();
            }
        });
    }

    private void calculateResults() {
        String a = editTextNumberDecimal.getText().toString();
        String b = editTextNumberDecimal2.getText().toString();
        String o = operatorTextView.getText().toString();

        try {
            double num1 = Double.parseDouble(a);
            double num2 = Double.parseDouble(b);
            double r = 0;

            switch (o) {
                case "+":
                    r = num1 + num2;
                    break;
                case "-":
                    r = num1 - num2;
                    break;
                case "*":
                    r = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        resultTextView.setText("");
                        Toast.makeText(MainActivity.this, "Деление на ноль невозможно",Toast.LENGTH_SHORT).show();
                        return;
                    }
                    r = num1 / num2;
                    break;
                default:
                    resultTextView.setText("");
                    return;
            }
            resultTextView.setText(String.valueOf(r));
        } catch (NumberFormatException e) {
            resultTextView.setText("Ошибка ввода");
        }
    }
}