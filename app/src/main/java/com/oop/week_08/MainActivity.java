package com.oop.week_08;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText input1, input2;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.inputFirstNumber);
        input2 = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(v -> calculate('+'));
        buttonMinus.setOnClickListener(v -> calculate('-'));
        buttonMultiply.setOnClickListener(v -> calculate('x'));
        buttonDivide.setOnClickListener(v -> calculate('/'));
    }

    private void calculate(char operator) {
        String str1 = input1.getText().toString();
        String str2 = input2.getText().toString();

        if (str1.isEmpty() || str2.isEmpty()) {
            textResult.setText("Enter numbers first!");
            return;
        }

        float num1 = Float.parseFloat(str1);
        float num2 = Float.parseFloat(str2);
        float result = 0;

        switch (operator) {
            case '+':
                result = num1 + num2; break;

            case '-':
                result = num1 - num2; break;

            case 'x':
                result = num1 * num2; break;

            case '/':
                if (num2 == 0) {
                    textResult.setText("Error: Div by 0");
                    return;
                }
                result = num1 / num2;
                break;
        }

        textResult.setText(String.valueOf(result));
    }
}