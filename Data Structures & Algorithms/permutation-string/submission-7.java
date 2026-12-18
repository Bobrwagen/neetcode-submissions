class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        int[] ctr = new int[26];
        for(char c: s1.toCharArray()) {
            freq[c-'a']++;
        }
        int l = 0;
        for(int r = 0; r < s2.length(); r++) {
            if(freq[s2.charAt(r)-'a'] == 0) {
                while(l <= r) {
                    ctr[s2.charAt(l++)-'a'] = 0;
                }
                continue;
            }
            ctr[s2.charAt(r)-'a']++;
            if(Arrays.equals(freq,ctr)) return true;
            while(ctr[s2.charAt(r)-'a'] > freq[s2.charAt(r)-'a']){
                ctr[s2.charAt(l++)-'a']--;
            }
        }
        return false;
    }
}
