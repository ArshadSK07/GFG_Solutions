class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<k;i++){
            if(arr[i]<0) pq.offer(i);
        }
        if(pq.isEmpty()) ans.add(0);
        else ans.add(arr[pq.peek()]);
        for(int i=k;i<arr.length;i++){
            if(arr[i]<0) pq.offer(i);
            int l=i-k+1;
            int r=k;
            while(pq.isEmpty()==false && pq.peek()<l)  pq.poll();
            if(pq.isEmpty()) ans.add(0);
            else{
                ans.add(arr[pq.peek()]);
            }
        }
        return ans;
    }
}