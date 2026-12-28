class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        // code here
        int [][] arr=new int[val.length][2];
        for(int i=0;i<val.length;i++){
            arr[i]=new int[]{val[i],wt[i]};
        }
        Arrays.sort(arr, (a, b) -> Double.compare(
            (double) b[0] / b[1],
            (double) a[0] / a[1]
        ));
        double totalval=0;
        for(int i= 0 ;i < val.length;i++){
            if(capacity >= arr[i][1]){
                totalval+=arr[i][0];
                capacity-=arr[i][1];
            }else{
                totalval += ((double) arr[i][0] / arr[i][1]) * capacity;
                break;
            }
        }
        return totalval;
    }
}