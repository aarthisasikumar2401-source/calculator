package com.calculator.calculator.service;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public String evaluate(String expression) {

        try {
            // Replace symbols from UI to exp4j format
            expression = expression.replace("×", "*");
            expression = expression.replace("÷", "/");
            expression = expression.replace("√", "sqrt"); // sqrt(x)
            expression = expression.replace("%", "/100"); // 50% → 50/100
            // Power is written as pow(a,b) in HTML, exp4j uses ^, we can replace
            expression = expression.replace("pow(", "("); // We'll handle ^ directly from UI if needed

            Expression exp = new ExpressionBuilder(expression)
                    .build();

            double result = exp.evaluate();

            // If integer, remove decimal
            if (result == (long) result)
                return String.valueOf((long) result);
            else
                return String.valueOf(result);

        } catch (Exception e) {
            return "Error";
        }
    }
}
