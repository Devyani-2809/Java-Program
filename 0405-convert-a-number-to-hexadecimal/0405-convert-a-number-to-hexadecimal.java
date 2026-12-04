class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }

        String hex = "0123456789abcdef";
        String result = "";

        for (int i = 0; i < 8 && num != 0; i++) {
            int rem = num & 15;
            result = hex.charAt(rem) + result;
            num = num >>> 4;
        }

        return result;
    }
}