class Solution {
    public boolean canAliceWin(int n) {
     int a = 10;
     
     boolean ans = true;
     while(n >= a){
     n -= a;
     a--;
    ans = !ans;
        
    } 
  return !ans;     
}
}