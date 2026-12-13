package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText space;
    double num1 = 0;
    String op = "";
    boolean clearNext = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        space = findViewById(R.id.textbox);
        Button equal = findViewById(R.id.equal);
        Button clear = findViewById(R.id.clear);
        Button nine = findViewById(R.id.nine);
        Button plus = findViewById(R.id.add);
        Button six = findViewById(R.id.six);
        Button seven = findViewById(R.id.seven);
        Button eight = findViewById(R.id.eight);
        Button minus = findViewById(R.id.sub);
        Button five = findViewById(R.id.five);
        Button four = findViewById(R.id.four);
        Button three = findViewById(R.id.three);
        Button multiply = findViewById(R.id.mul);
        Button zero = findViewById(R.id.zero);
        Button one = findViewById(R.id.one);
        Button two = findViewById(R.id.two);
        Button divide = findViewById(R.id.div);

        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("0");
            }
        });

        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("1");
            }
        });

        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("2");
            }
        });

        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("3");
            }
        });

        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("4");
            }
        });

        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("5");
            }
        });

        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("6");
            }
        });

        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("7");
            }
        });

        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("8");
            }
        });

        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typeNumber("9");
            }
        });

        // Operator buttons (+, -, *, /)
        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectOperator("+");
            }
        });

        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectOperator("-");
            }
        });

        multiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectOperator("*");
            }
        });

        divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectOperator("/");
            }
        });

        // Equal button (=)
        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = space.getText().toString();
                if (op.isEmpty() || clearNext || text.isEmpty() || text.equals("Cannot be divided by zero")) {
                    return;
                }

                double num2 = Double.parseDouble(text);
                double result = 0;

                if (op.equals("+")) {
                    result = num1 + num2;
                } else if (op.equals("-")) {
                    result = num1 - num2;
                } else if (op.equals("*")) {
                    result = num1 * num2;
                } else if (op.equals("/")) {
                    if (num2 == 0) {
                        space.setText("Cannot be divided by zero");
                        op = "";
                        clearNext = true;
                        return;
                    }
                    result = num1 / num2;
                }

                space.setText(String.valueOf(result));
                op = "";
                clearNext = true;
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                space.setText("");
                num1 = 0;
                op = "";
                clearNext = false;
            }
        });
    }

    private void typeNumber(String digit) {
        if (clearNext || space.getText().toString().equals("Cannot be divided by zero")) {
            space.setText("");
            clearNext = false;
        }
        space.append(digit);
    }

    private void selectOperator(String chosenOp) {
        String text = space.getText().toString();
        if (text.isEmpty() || text.equals("Cannot be divided by zero")) {
            return;
        }
        if (!op.isEmpty() && clearNext) {
            op = chosenOp;
            space.setText(chosenOp);
            return;
        }
        num1 = Double.parseDouble(text);
        op = chosenOp;
        space.setText(chosenOp);
        clearNext = true;
    }
}