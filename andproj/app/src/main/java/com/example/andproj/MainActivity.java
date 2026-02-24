package com.example.andproj;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    private EditText input1, input2;
    private RadioGroup radioGroup;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.inputNumber1);
        input2 = findViewById(R.id.inputNumber2);
        radioGroup = findViewById(R.id.radioGroupOperations);
        textResult = findViewById(R.id.textResult);
        Button btnOk = findViewById(R.id.btnOk);

        btnOk.setOnClickListener(v -> calculateResult());
    }

    private void calculateResult() {
        String s1 = input1.getText().toString().trim();
        String s2 = input2.getText().toString().trim();
        int checkedId = radioGroup.getCheckedRadioButtonId();

        if (s1.isEmpty() || s2.isEmpty() || checkedId == -1) {
            Toast.makeText(this, "Будь ласка, завершіть введення всіх даних!", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            double num1 = Double.parseDouble(s1);
            double num2 = Double.parseDouble(s2);
            double result;

            if (checkedId == R.id.radioAdd) {
                result = num1 + num2;
            } else if (checkedId == R.id.radioSubtract) {
                result = num1 - num2;
            } else if (checkedId == R.id.radioMultiply) {
                result = num1 * num2;
            } else {
                return;
            }

            textResult.setText(String.format(Locale.US, "Результат: %.2f", result));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Помилка формату чисел", Toast.LENGTH_SHORT).show();
        }
    }
}