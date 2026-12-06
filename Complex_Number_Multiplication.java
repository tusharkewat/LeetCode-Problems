// LeetCode 537. Complex Number Multiplication
// Complexity
// Time: O(1)
// Space: O(1)

public class Complex_Number_Multiplication {
    public static String complexNumberMultiply(String num1, String num2) {

        int pos1 = num1.indexOf('+');
        int pos2 = num2.indexOf('+');

        int a = Integer.parseInt(num1.substring(0, pos1));
        int b = Integer.parseInt(num1.substring(pos1 + 1, num1.length() - 1));

        int c = Integer.parseInt(num2.substring(0, pos2));
        int d = Integer.parseInt(num2.substring(pos2 + 1, num2.length() - 1));

        int real = a * c - b * d;
        int imaginary = a * d + b * c;

        return real + "+" + imaginary + "i";
    }

    public static void main(String[] args) {
        String num1 = "1+1i";
        String num2 = "1+1i";

        System.out.println(complexNumberMultiply(num1, num2));
    }
}
