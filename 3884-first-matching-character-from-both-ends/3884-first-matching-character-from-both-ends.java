class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i;
     for(i=0;i<n;i++){
        if(s.charAt(i)==s.charAt(n-i-1)){
            break;
        }
     }   
     if(i==n){
        return -1;
     }
     return i;
    }
}