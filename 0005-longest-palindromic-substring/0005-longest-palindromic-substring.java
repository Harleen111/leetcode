class Solution {

    int maxLen = 0;
    int mleft = 0;

    public void checkThoughCenter(String s, int l, int r) {

        int n = s.length();

        while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }

        int len = r - l - 1;

        if (len > maxLen) {
            maxLen = len;
            mleft = l + 1;
        }
    }

    public String longestPalindrome(String s) {

        int n = s.length();

        for (int i = 0; i < n; i++) {

            // Odd length
            checkThoughCenter(s, i, i);

            // Even length
            checkThoughCenter(s, i, i + 1);

            if (maxLen == n)
                return s;
        }

        return s.substring(mleft, mleft + maxLen);
    }
}