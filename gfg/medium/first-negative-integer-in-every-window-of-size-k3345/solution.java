class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        Queue<Integer> pq = new LinkedList<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<k;i++){
            if(arr[i]<0) pq.offer(i);
        }
        if(pq.isEmpty()) ans.add(0);
        else ans.add(arr[pq.element()]);
        for(int i=k;i<arr.length;i++){
            if(arr[i]<0) pq.offer(i);
            int l=i-k+1;
            int r=k;
            if(pq.isEmpty()==false && pq.element()<l)  pq.poll();
            if(pq.isEmpty()) ans.add(0);
            else{
                ans.add(arr[pq.element()]);
            }
        }
        return ans;
    }
}