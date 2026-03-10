package org.example.cardgame;

import java.util.Stack;

public class ExpressionEvaluator {

    public static double evaluate(String expression) {
        return evaluatePostfix(infixToPostfix(expression));
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static int precedence(char op) {
        return (op == '+' || op == '-') ? 1 : 2;
    }

    private static String infixToPostfix(String expr) {
        StringBuilder output = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (char c : expr.replaceAll("\\s+", "").toCharArray()) {
            if (Character.isDigit(c)) {
                output.append(c);
            } else if (isOperator(c)) {
                output.append(" ");
                while (!stack.isEmpty() && isOperator(stack.peek()) &&
                        precedence(stack.peek()) >= precedence(c)) {
                    output.append(stack.pop()).append(" ");
                }
                stack.push(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(" ").append(stack.pop());
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            output.append(" ").append(stack.pop());
        }

        return output.toString();
    }

    private static double evaluatePostfix(String postfix) {
        Stack<Double> stack = new Stack<>();

        for (String token : postfix.trim().split("\\s+")) {
            if (token.matches("\\d+")) {
                stack.push(Double.parseDouble(token));
            } else if (token.length() == 1 && isOperator(token.charAt(0))) {
                double b = stack.pop();
                double a = stack.pop();
                switch (token.charAt(0)) {
                    case '+' -> stack.push(a + b);
                    case '-' -> stack.push(a - b);
                    case '*' -> stack.push(a * b);
                    case '/' -> stack.push(a / b);
                }
            }
        }
        return stack.pop();
    }
}
