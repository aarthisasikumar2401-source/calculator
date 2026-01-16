package com.calculator.calculator.controller;

import com.calculator.calculator.model.History;
import com.calculator.calculator.repository.HistoryRepository;
import com.calculator.calculator.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CalculatorController {

    private String expression = "";

    private final CalculatorService calculatorService;
    private final HistoryRepository historyRepository;

    public CalculatorController(CalculatorService calculatorService,
                                HistoryRepository historyRepository) {
        this.calculatorService = calculatorService;
        this.historyRepository = historyRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("expression", expression);
        model.addAttribute("history", historyRepository.findAll());
        return "Calculator";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam("btn") String btn, Model model) {

        if (btn.equals("C")) {
            expression = "";
        }
        else if (btn.equals("=")) {
            try {
                String result = calculatorService.evaluate(expression);

                History h = new History();
                h.setExpression(expression);
                h.setResult(result);
                historyRepository.save(h);

                expression = result; // Android behavior
            } catch (Exception e) {
                expression = "Error";
            }
        }
        else {
            expression += btn; // append number/operator
        }

        model.addAttribute("expression", expression);
        model.addAttribute("history", historyRepository.findAll());

        return "Calculator";
    }
}
