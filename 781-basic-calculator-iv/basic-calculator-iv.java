import java.util.*;

class Solution {
    class Poly {
        // Maps a sorted list of variables (e.g., ["a", "b"]) to its coefficient
        Map<List<String>, Integer> terms = new HashMap<>();

        Poly() {}

        Poly(List<String> vars, int coeff) {
            if (coeff != 0) {
                terms.put(vars, coeff);
            }
        }

        Poly add(Poly other) {
            Poly res = new Poly();
            res.terms.putAll(this.terms);
            for (Map.Entry<List<String>, Integer> entry : other.terms.entrySet()) {
                res.terms.merge(entry.getKey(), entry.getValue(), Integer::sum);
                if (res.terms.get(entry.getKey()) == 0) {
                    res.terms.remove(entry.getKey());
                }
            }
            return res;
        }

        Poly sub(Poly other) {
            Poly res = new Poly();
            res.terms.putAll(this.terms);
            for (Map.Entry<List<String>, Integer> entry : other.terms.entrySet()) {
                res.terms.merge(entry.getKey(), -entry.getValue(), Integer::sum);
                if (res.terms.get(entry.getKey()) == 0) {
                    res.terms.remove(entry.getKey());
                }
            }
            return res;
        }

        Poly mul(Poly other) {
            Poly res = new Poly();
            for (Map.Entry<List<String>, Integer> e1 : this.terms.entrySet()) {
                for (Map.Entry<List<String>, Integer> e2 : other.terms.entrySet()) {
                    List<String> mergedVars = new ArrayList<>(e1.getKey());
                    mergedVars.addAll(e2.getKey());
                    Collections.sort(mergedVars);
                    
                    int newCoeff = e1.getValue() * e2.getValue();
                    res.terms.merge(mergedVars, newCoeff, Integer::sum);
                    if (res.terms.get(mergedVars) == 0) {
                        res.terms.remove(mergedVars);
                    }
                }
            }
            return res;
        }

        List<String> toFormattedList() {
            List<List<String>> keys = new ArrayList<>(terms.keySet());
            keys.sort((a, b) -> {
                if (a.size() != b.size()) {
                    return Integer.compare(b.size(), a.size()); // Descending degree
                }
                for (int i = 0; i < a.size(); i++) {
                    int cmp = a.get(i).compareTo(b.get(i)); // Lexicographical
                    if (cmp != 0) return cmp;
                }
                return 0;
            });

            List<String> result = new ArrayList<>();
            for (List<String> key : keys) {
                int coeff = terms.get(key);
                if (coeff == 0) continue;
                StringBuilder sb = new StringBuilder();
                sb.append(coeff);
                for (String var : key) {
                    sb.append("*").append(var);
                }
                result.add(sb.toString());
            }
            return result;
        }
    }

    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Integer> evalMap = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) {
            evalMap.put(evalvars[i], evalints[i]);
        }

        Deque<Poly> operands = new ArrayDeque<>();
        Deque<Character> operators = new ArrayDeque<>();
        int n = expression.length();

        for (int i = 0; i < n; i++) {
            char c = expression.charAt(i);
            if (c == ' ') continue;

            if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (operators.peek() != '(') {
                    compute(operands, operators);
                }
                operators.pop(); // Remove '('
            } else if (c == '+' || c == '-' || c == '*') {
                while (!operators.isEmpty() && operators.peek() != '(' && precedence(operators.peek()) >= precedence(c)) {
                    compute(operands, operators);
                }
                operators.push(c);
            } else if (Character.isDigit(c)) {
                int num = 0;
                while (i < n && Character.isDigit(expression.charAt(i))) {
                    num = num * 10 + (expression.charAt(i) - '0');
                    i++;
                }
                i--;
                operands.push(new Poly(Collections.emptyList(), num));
            } else if (Character.isLetter(c)) {
                StringBuilder var = new StringBuilder();
                while (i < n && Character.isLetter(expression.charAt(i))) {
                    var.append(expression.charAt(i));
                    i++;
                }
                i--;
                String varName = var.toString();
                if (evalMap.containsKey(varName)) {
                    operands.push(new Poly(Collections.emptyList(), evalMap.get(varName)));
                } else {
                    operands.push(new Poly(Collections.singletonList(varName), 1));
                }
            }
        }

        while (!operators.isEmpty()) {
            compute(operands, operators);
        }

        return operands.isEmpty() ? Collections.emptyList() : operands.pop().toFormattedList();
    }

    private int precedence(char op) {
        if (op == '*') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    private void compute(Deque<Poly> operands, Deque<Character> operators) {
        Poly b = operands.pop();
        Poly a = operands.pop();
        char op = operators.pop();

        if (op == '+') operands.push(a.add(b));
        else if (op == '-') operands.push(a.sub(b));
        else if (op == '*') operands.push(a.mul(b));
    }
}
