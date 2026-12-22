class Solution {
    public int binaryToDecimal(String b) {
        int decimal = 0;
        int power = 0;
        for (int i = b.length() - 1; i >= 0; i--) {
                    int bit = b.charAt(i) - '0';

                    decimal += bit * Math.pow(2, power);
                    power++;
                }
        return decimal;
    }
}