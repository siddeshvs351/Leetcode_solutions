class Solution {
    public int countValidPrefixes(String s) {
        int count=0;
        char[] arr=s.toCharArray();
        int zero=0;
        int one=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]=='0'){
                zero++;
            }else{
                one++;
            }
            if(Math.abs(zero-one)<=1){
                count++;
            }
            
        }
        return count;
        
    }
}