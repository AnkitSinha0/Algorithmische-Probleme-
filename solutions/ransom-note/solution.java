class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // int a = ransomNote.length();
        // int b = magazine.length();
        int [] cnt = new int[26];
        for(char c : magazine.toCharArray()){
            cnt[c - 'a']++;
        }
        for(char c : ransomNote.toCharArray()){
            int ind = c - 'a';
            if(cnt[ind]>0){
                cnt[ind]--;
            }else{
                return false;
            }
        }

        return true;
    }
}