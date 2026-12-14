class Solution {
    public String removeDuplicates(String s) {
        char[] a=s.toCharArray();
        int top=-1;
        for(char c:a){
            if(top>=0 && a[top]==c){
                top--;
            }
            else{
                a[++top]=c;
            }
        }
        String result="";
        for(int i=0;i<=top;i++){
            result+=a[i];
        }
        return result;
    }
}