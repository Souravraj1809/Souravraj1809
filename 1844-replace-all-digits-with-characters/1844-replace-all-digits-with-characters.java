class Solution {
    public String replaceDigits(String s) {
        String temp = "";
        for(int i=0;i<s.length();i++){
            if(i % 2==0){
                temp += s.charAt(i);
            }
            else{
            char ch = s.charAt(i-1);
            int num = s.charAt(i) - '0';
            
            temp += shift(ch,num);
            }
            
        }
        return temp;
    }
    String shift(char ch,int num){
      return "" + (char)(ch + num);
    }
}