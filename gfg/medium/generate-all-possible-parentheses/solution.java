class Solution {
    public static void fun(String s,int open,int close,int n,ArrayList<String> ans){
        if(open > n/2 || close > open) return;
        if(s.length() == n) {
            ans.add(s);
            return;
        }
        fun(s+"(" ,open+1,close,n,ans);
        fun(s+")" ,open,close+1,n,ans);
    }
    public ArrayList<String> generateParentheses(int n) {
        // code here
        ArrayList<String> ans = new ArrayList();
        fun("",0,0,n,ans);
        return ans;
    }
}