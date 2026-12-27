class Solution {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int k = 0; k < s.length(); k++) {
            if (freq[s.charAt(k) - 'a'] == 1) {
                return k;   
            }
        }

        return -1;
    }
}