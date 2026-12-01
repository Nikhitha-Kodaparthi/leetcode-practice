
class Solution {
    public boolean isNumber(String s) {

        boolean digit = false;
        boolean dot = false;
        boolean exponent = false;
        boolean digitAfterE = true;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                digit = true;

                if (exponent) {
                    digitAfterE = true;
                }
            }

            else if (ch == '+' || ch == '-') {
                // Sign is allowed only at the beginning
                // or immediately after e/E
                if (i > 0 && s.charAt(i - 1) != 'e'
                        && s.charAt(i - 1) != 'E') {
                    return false;
                }
            }

            else if (ch == '.') {
                // Dot cannot appear after exponent
                // or more than once
                if (dot || exponent) {
                    return false;
                }
                dot = true;
            }

            else if (ch == 'e' || ch == 'E') {
                // Exponent needs a digit before it
                // and can appear only once
                if (exponent || !digit) {
                    return false;
                }

                exponent = true;
                digitAfterE = false;
            }

            else {
                return false;
            }
        }

        return digit && digitAfterE;
    }
}