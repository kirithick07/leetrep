class Solution {
    public int minDeletion(String s, int k) {
        int freq[]=new int[26];
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        int st=0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                st=i;
                break;
            }
        }
        int ans=0;
        for(int i=st;i<26-k;i++){
            ans+=freq[i];
        }
        return ans;
    }
}