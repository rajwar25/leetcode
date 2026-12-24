class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character,Integer> mp=new HashMap<>();
        for(char c : word.toCharArray())
        {
            mp.put(c, mp.getOrDefault(c,0)+1);
        }
        int total=0;
        for(int i=0;i<chars.length();i++)
        {
            char c=chars.charAt(i);
            int cnt=mp.getOrDefault(c,0);
            total+=Math.min(cnt,limits[i]);
        }
        return total;
    }
}