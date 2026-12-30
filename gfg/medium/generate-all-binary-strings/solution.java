class Solution {
    public static void fun(String s,int n,ArrayList<String> ans){
        if(s.length() == n){
            ans.add(s);
            return;
        }
        fun(s+"0",n,ans);
        fun(s+"1",n,ans);
    }
    public ArrayList<String> binstr(int n) {
        // code here
        ArrayList<String> ans = new ArrayList();
        fun("",n,ans);
        return ans;
    }
}
