Question - 3
Valid Anagram 
LeetCode 242 
Using sorting 
class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1, arr2)){
            return true;
        }
        return false;
    }
}

Time - O(NLogN)
Space - O(N)

Optimal 
Using Freq Array
class Solution {
    public boolean isAnagram(String s, String t) {
        int[] freq = new int[26];
        if(s.length() != t.length()){
            return false;
        }
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for(int i = 0; i < freq.length; i++){
            if(freq[i] != 0){
                return false;
            }
        }
        return true;
    }
}

Time - O(N)
Space - O(1)


  
