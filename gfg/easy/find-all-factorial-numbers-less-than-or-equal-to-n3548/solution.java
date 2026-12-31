class Solution {
    public ArrayList<Long> factorialNumbers(long n) {
        // code here
        ArrayList<Long> ans = new ArrayList();
        long fact=1;
        long i=1;
        while(fact <= n){
            ans.add(fact);
            i++;
            fact*=i;
        }
        return ans;
    }
}