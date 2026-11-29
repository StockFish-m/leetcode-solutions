class Solution {
    public boolean isAnagram(String s, String t) {
       // solution 1:
        //  if(s.length() != t.length())
        //  return false;
        // char[] sa = s.toCharArray();
        // char[] ta = t.toCharArray();
        // Arrays.sort(sa);
        // Arrays.sort(ta);
        // return Arrays.equals(sa,ta);  
      // solution 2:

      int[] count = new int[26];
      if (s.length() != t.length()) return false;
      for(int i = 0; i < s.length() ; i++){
        count[s.charAt(i) - 'a']++;
        count[t.charAt(i) - 'a']--;
      }
      for(int i = 0; i < 26 ; i++){
      if(count[i] != 0)
        return false;
           
      }
      return true; 
    }
}