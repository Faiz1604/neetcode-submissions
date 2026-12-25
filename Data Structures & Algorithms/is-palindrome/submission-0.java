class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                str.append(s.charAt(i));
            }
        }
        int i = 0;
        int j = str.length() - 1;
        while (i < j) {
            if (Character.toLowerCase(str.charAt(i)) != Character.toLowerCase(str.charAt(j))) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }
}
