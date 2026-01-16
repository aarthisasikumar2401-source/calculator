package com.calculator.calculator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "history")
public class History {

    @Id
    private String id;

    private String expression;
    private String result;

    // Constructors
    public History() {}

    public History(String expression, String result) {
        this.expression = expression;
        this.result = result;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getExpression() {
        return expression;
    }

    public String getResult() {
        return result;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setExpression(String expression) {
        this.expression = expression; // ❌ NO RETURN HERE
    }

    public void setResult(String result) {
        this.result = result; // ❌ NO RETURN HERE
    }
}
