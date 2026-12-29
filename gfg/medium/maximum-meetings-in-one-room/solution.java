class data {
    int start;
    int end;
    int pos;
    data(int start,int end,int pos){
        this.start=start;
        this.end=end;
        this.pos=pos;
    }
}

class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        // code here
        data [] arr = new data [s.length];
        for(int i=0;i<s.length;i++){
            arr[i]=new data(s[i],f[i],i);
        }
        ArrayList<Integer> ans = new ArrayList();
        Arrays.sort(arr,(a,b)->a.end-b.end);
        int freetime = arr[0].end;
        ans.add(arr[0].pos+1);
        for(int i=1;i<arr.length;i++){
            if(arr[i].start > freetime){
                freetime=arr[i].end;
                ans.add(arr[i].pos+1);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}