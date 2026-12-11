class Solution {
    public int[] executeInstructions(int n, int[] startPos, String s) {
       
        int m = s.length();
        int[] ans = new int[m];

        for (int i = 0; i < m; i++) {
            int r = startPos[0];
            int c = startPos[1];
            boolean b = true;
            for (int j = i; j < m; j++) {
                if (s.charAt(j) == 'R')
                    c += 1;
                else if (s.charAt(j) == 'L')
                    c -= 1;
                else if (s.charAt(j) == 'U')
                    r -= 1;
                else 
                    r += 1;
                    
                if (r == n || r == -1 || c == n || c == -1) {
                    b = false;
                    ans[i] = j - i;
                    break;
                }
            }
            if (b)
                ans[i] = m - i;
        }
        return ans;
    }
}