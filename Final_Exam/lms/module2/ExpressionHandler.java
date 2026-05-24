package Final_Exam.lms.module2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class ExpressionHandler {

    // level operator
    private static final Map<Character, Integer> PRECEDENCE = Map.of(
        '+', 1,
        '-', 1,
        '*', 2,
        '/', 2,
        '^', 3
    );

    public String infixToPostfix(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Expression cannot be null or blank.");
        }

        StringBuilder output  = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>(); // Operator stack

        String clean = expression.replaceAll("\\s+", ""); // Remove spasi
        int i = 0;

        // scan setiap karakter
        while (i < clean.length()) {
            char token = clean.charAt(i);

            // Handle multi-digit number
            if (Character.isDigit(token)) {
                output.append(' '); // delimiter

                // Loop sampai bertemu operator
                while (i < clean.length() && Character.isDigit(clean.charAt(i))) {
                    output.append(clean.charAt(i));
                    i++;
                }
                continue;
            }

            // Handle kurung buka
            if (token == '(') {
                stack.push(token);
                i++;
                continue;
            }

            // Hanlde kurung tutup
            if (token == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(' ').append(stack.pop());
                }

                // Exception
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Mismatched parentheses: unexpected ')' in expression."
                    );
                }
                stack.pop(); // hapus'(' dari stack
                i++;
                continue;
            }

            // handle precedence
            if (PRECEDENCE.containsKey(token)) {
                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && PRECEDENCE.containsKey(stack.peek())
                        && compareOperator(stack.peek(), token)) {
                    output.append(' ').append(stack.pop());
                }
                stack.push(token);
                i++;
                continue;
            }
        }

        // Pop sisa operators dari stack
        while (!stack.isEmpty()) {
            char remaining = stack.pop();
            if (remaining == '(') {
                throw new IllegalArgumentException(
                    "Mismatched parentheses: unclosed '(' in expression."
                );
            }
            output.append(' ').append(remaining);
        }

        return output.toString().trim();
    }

    // Bandingkan level operator
    private boolean compareOperator(char stackOp, char currentOp) {
        int stackPrec   = PRECEDENCE.getOrDefault(stackOp, 0);
        int currentPrec = PRECEDENCE.getOrDefault(currentOp, 0);

        // pop jika operator pangkat
        if (currentOp == '^') {
            return stackPrec > currentPrec;
        }
        // pop jika lebih besar atau sama dengan
        return stackPrec >= currentPrec;
    }

    public double evaluatePostfix(String postfixExpression) {
        // valisadi null
        if (postfixExpression == null || postfixExpression.isBlank()) {
            throw new IllegalArgumentException("Postfix expression cannot be null or blank.");
        }

        Deque<Double> stack = new ArrayDeque<>(); // Operand stack
        String[] tokens = postfixExpression.trim().split("\\s+"); // split by delimiter spasi

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            // Case 1: Operand — push to stack
            // handle operand
            if (isNumeric(token)) {
                stack.push(Double.parseDouble(token));
                continue;
            }

            // Handle operator
            if (token.length() == 1 && PRECEDENCE.containsKey(token.charAt(0))) {
                // exception jika operand kurang
                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                        "Malformed postfix expression: insufficient operands for operator '"
                        + token + "'."
                    );
                }

                // pop 2 operand
                double operand2 = stack.pop(); // operand kanan
                double operand1 = stack.pop(); // operand kiri

                // hitung
                double result = applyOperator(token.charAt(0), operand1, operand2);
                stack.push(result);
                continue;
            }
        }

        // Exception jika sisa stack lebih dari 1
        if (stack.size() != 1) {
            throw new IllegalArgumentException(
                "Malformed postfix expression: " + stack.size()
                + " value(s) remain on stack (expected 1)."
            );
        }

        return stack.pop();
    }

    // hitung operasi
    private double applyOperator(char op, double operand1, double operand2) {
        return switch (op) {
            case '+' -> operand1 + operand2;
            case '-' -> operand1 - operand2;
            case '*' -> operand1 * operand2;
            case '/' -> {
                // Exception pembagian dengan 0
                if (operand2 == 0)
                    throw new ArithmeticException("Division by zero in expression.");
                yield operand1 / operand2;
            }
            case '^' -> Math.pow(operand1, operand2);
            // Exception jika bukan operator matematika
            default  -> throw new IllegalArgumentException("Unsupported operator: " + op);
        };
    }

    // Check numeric
    private boolean isNumeric(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Evaluasi infix
    public double evaluateInfix(String infixExpression) {
        System.out.println("Infix\t: " + infixExpression);
        String postfix = infixToPostfix(infixExpression);
        System.out.println("Postfix\t: " + postfix);
        double result = evaluatePostfix(postfix);
        System.out.println("Result\t: " + result + "\n");
        return result;
    }
}
