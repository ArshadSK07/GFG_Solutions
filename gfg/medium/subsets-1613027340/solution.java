class Solution {
    public static void fun(int idx , int [] arr, ArrayList<Integer> list ,ArrayList<ArrayList<Integer>> ans ){
        if(idx == arr.length){
            ans.add(new ArrayList(list));
            return;
        }
        list.add(arr[idx]);
        fun(idx+1,arr,list,ans);
        list.remove(list.get(list.size()-1));
        fun(idx+1,arr,list,ans);
    }
    public ArrayList<ArrayList<Integer>> subsets(int arr[]) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList();
        ArrayList<Integer> list = new ArrayList();
        fun(0,arr,list,ans);
        return ans;
    }
}