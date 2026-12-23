class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> hashSet = new HashSet<>();
        int maxNumber = 0;
        int j = 0;
        int i = 0;

        while (i < s.length()) {
            char c = s.charAt(i);
            if (hashSet.contains(c)) {
                hashSet.clear();
                j++;
                i = j;

            } else {
                hashSet.add(c);
                i++;
                maxNumber = Math.max(maxNumber, i - j);

            }
        }

        return maxNumber;

    }
}