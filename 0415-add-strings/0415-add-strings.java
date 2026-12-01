class Solution {
    public String addStrings(String num1, String num2) {

// class Solution {
//     public String addStrings(String s, String t) {

        char[] a = num1.toCharArray();
        char[] b = num2.toCharArray();

        int i = a.length - 1;
        int j = b.length - 1;

        int carry = 0;
        int sum = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {

            int x = 0;
            int y = 0;

            if (i >= 0) {
                x = a[i] - '0';
            }

            if (j >= 0) {
                y = b[j] - '0';
            }

            sum = x + y + carry;
            carry = sum / 10;

            int digit = sum % 10;
            result.append(digit);

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}

 