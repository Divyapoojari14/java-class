class PowerCalculator {
    static int power(int base, int exponent) {
        int result = 1;
        for (int i = 1; i <= exponent; i++) {
            result = result * base;
        }
        return result;
    }
    public static void main(String[] args) {
        int base = 2;
        int exponent = 5;
        int answer = power(base, exponent);
        System.out.println(base + " raised to " + exponent + " is: " + answer);
    }
}