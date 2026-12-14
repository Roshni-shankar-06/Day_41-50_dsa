class Solution {
    public boolean isRationalEqual(String s, String t) {
        long[] fracS = toFraction(s);
        long[] fracT = toFraction(t);
        return fracS[0] == fracT[0] && fracS[1] == fracT[1];
    }

    private long[] toFraction(String s) {
        int dotIdx = s.indexOf('.');
        if (dotIdx == -1) {
            return new long[]{Long.parseLong(s), 1};
        }

        long integerPart = Long.parseLong(s.substring(0, dotIdx));
        int openParen = s.indexOf('(');

        // Case 1: No repeating part (e.g., "0.5" or "1.")
        if (openParen == -1) {
            String nonRepStr = s.substring(dotIdx + 1);
            if (nonRepStr.isEmpty()) {
                return new long[]{integerPart, 1};
            }
            long nonRep = Long.parseLong(nonRepStr);
            long denom = (long) Math.pow(10, nonRepStr.length());
            long num = integerPart * denom + nonRep;
            long g = gcd(num, denom);
            return new long[]{num / g, denom / g};
        }

        // Case 2: Has repeating part (e.g., "0.1(6)" or "1.(9)")
        String nonRepStr = s.substring(dotIdx + 1, openParen);
        String repStr = s.substring(openParen + 1, s.length() - 1);

        long nonRep = nonRepStr.isEmpty() ? 0 : Long.parseLong(nonRepStr);
        long rep = Long.parseLong(repStr);

        long pow10NonRep = (long) Math.pow(10, nonRepStr.length());
        long nines = (long) Math.pow(10, repStr.length()) - 1;

        long denom = pow10NonRep * nines;
        long num = integerPart * denom + nonRep * nines + rep;
        long g = gcd(num, denom);

        return new long[]{num / g, denom / g};
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}
