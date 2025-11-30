package com.example.calculator; //

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;

    private Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnDot;
    private Button btnC, btnCE, btnPlus, btnMinus, btnMultiply, btnDivide, btnEqual;

    // ==== calculator state ====
    private double firstNumber = 0;
    private String currentNumber = "";   // the number we are typing now
    private String expression = "";      // what we show, e.g. 7*7
    private String operator = "";        // +, -, ×, ÷
    private boolean hasOperator = false; // true after user presses an operator

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ----- find views -----
        tvResult = findViewById(R.id.tvResult);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btnDot = findViewById(R.id.btnDot);

        btnC = findViewById(R.id.btnC);
        btnCE = findViewById(R.id.btnCE);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        btnEqual = findViewById(R.id.btnEqual);

        // ============== NUMBER BUTTONS (0-9 and .) ==============
        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                String digit = b.getText().toString();

                // don't allow two dots in the same number
                if (digit.equals(".") && currentNumber.contains(".")) {
                    return;
                }

                currentNumber += digit;   // e.g. "7", then "77"
                expression += digit;      // e.g. "7*", then "7*7"
                if (expression.isEmpty()) {
                    tvResult.setText("0");
                } else {
                    tvResult.setText(expression);
                }
            }
        };

        btn0.setOnClickListener(numberClickListener);
        btn1.setOnClickListener(numberClickListener);
        btn2.setOnClickListener(numberClickListener);
        btn3.setOnClickListener(numberClickListener);
        btn4.setOnClickListener(numberClickListener);
        btn5.setOnClickListener(numberClickListener);
        btn6.setOnClickListener(numberClickListener);
        btn7.setOnClickListener(numberClickListener);
        btn8.setOnClickListener(numberClickListener);
        btn9.setOnClickListener(numberClickListener);
        btnDot.setOnClickListener(numberClickListener);

        // ============== OPERATOR BUTTONS (+, -, ×, ÷) ==============
        View.OnClickListener operatorClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                String op = b.getText().toString();

                // if user presses operator first, do nothing
                if (currentNumber.isEmpty() && !hasOperator) {
                    return;
                }

                // first time pressing an operator
                if (!hasOperator) {
                    firstNumber = Double.parseDouble(currentNumber);
                    hasOperator = true;
                }

                operator = op;
                expression += op;     // show "7+"
                tvResult.setText(expression);

                // now we start typing the second number
                currentNumber = "";
            }
        };

        btnPlus.setOnClickListener(operatorClickListener);
        btnMinus.setOnClickListener(operatorClickListener);
        btnMultiply.setOnClickListener(operatorClickListener);
        btnDivide.setOnClickListener(operatorClickListener);

        // ============== EQUAL BUTTON (=) ==============
        btnEqual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!hasOperator || currentNumber.isEmpty()) {
                    // nothing to calculate
                    return;
                }

                double secondNumber = Double.parseDouble(currentNumber);
                double result = 0;

                switch (operator) {
                    case "+":
                        result = firstNumber + secondNumber;
                        break;
                    case "-":
                        result = firstNumber - secondNumber;
                        break;
                    case "×":
                        result = firstNumber * secondNumber;
                        break;
                    case "÷":
                        if (secondNumber == 0) {
                            tvResult.setText("Error");
                            resetAll();
                            return;
                        }
                        result = firstNumber / secondNumber;
                        break;
                }

                // show only the result after =
                tvResult.setText(String.valueOf(result));

                // prepare for next operations starting from the result
                expression = String.valueOf(result);
                currentNumber = expression;
                firstNumber = result;
                operator = "";
                hasOperator = false;
            }
        });

        // ============== CLEAR BUTTONS (C and CE) ==============
        // C: clear everything
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
                tvResult.setText("0");
            }
        });

        // CE: also clear everything for now (you can change later)
        btnCE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
                tvResult.setText("0");
            }
        });
    }

    private void resetAll() {
        firstNumber = 0;
        currentNumber = "";
        expression = "";
        operator = "";
        hasOperator = false;
    }
}
