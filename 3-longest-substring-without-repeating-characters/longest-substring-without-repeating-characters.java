class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low = 0 ;
        int maxLen = 0;
        int n = s.length();

       Map<Character , Integer > freq = new HashMap<>();

        for(int high = 0;high < n ; high++){
            char ch = s.charAt(high);

            if(freq.containsKey(ch)){
                low = Math.max(low,freq.get(ch)+1);
            }
            freq.put(ch,high);

            maxLen = Math.max(maxLen , high-low+1);
        }
        return maxLen;
    }
}