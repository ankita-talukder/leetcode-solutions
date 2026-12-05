class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int maxFruit = 0;
        int n = fruits.length;

        HashMap<Integer , Integer> freq = new HashMap<>();

        for(int right = 0 ; right < n ; right++){
            freq.put(fruits[right] , freq.getOrDefault(fruits[right], 0) +1);
            
            while(freq.size() > 2){
                int leftFruit = fruits[left];
                freq.put(fruits[left] , freq.get(fruits[left]) -1);

                if(freq.get(fruits[left]) == 0)
                    freq.remove(fruits[left]);
                
                left++;
            }
            maxFruit = Math.max(maxFruit , right - left +1);
        }
        return maxFruit;
    }
}