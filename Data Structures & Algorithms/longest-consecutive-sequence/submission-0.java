class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for(int num : nums) {
            numbers.add(num);
        }

        int lcs = 0;
        // search for lcs
        for(int num: numbers) {
            // just count when start of sequence
            if(!numbers.contains(num-1))  {
                int currentNum = num;
                int length = 1;

                while(numbers.contains(currentNum + 1)) {
                    currentNum++;
                    length++;
                }
                lcs = Math.max(lcs, length);
            }
        }
    
        return lcs;
    }
}
