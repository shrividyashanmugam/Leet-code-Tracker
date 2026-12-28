// Last updated: 12/28/2026, 3:09:25 PM
1class Solution {
2   public boolean isPalindrome(String s) {
3        
4        char[] Chars = s.toCharArray();
5
6        int left = 0;
7        int right = s.length() - 1;
8
9        while (left < right) {
10
11            if (!Character.isLetterOrDigit(Chars[left])) {
12                left++;
13            } else if (!Character.isLetterOrDigit(Chars[right])) {
14                right--;
15            } else {
16                if (Character.toLowerCase(Chars[left]) != Character.toLowerCase(Chars[right])) {
17                    return false;
18                }
19                left++;
20                right--;
21            }
22        }
23
24        return true;
25    }
26}