class Solution {
    public boolean isPalindrome(String s) {
        s = s.toUpperCase();
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            char left = s.charAt(i);
            char right = s.charAt(j);

            if (!isAlphanumeric(left)) {
                i++;
            } 
            else if (!isAlphanumeric(right)) {
                j--;
            } 
            else {
                if (left != right) {
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }

    private boolean isAlphanumeric(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
}
