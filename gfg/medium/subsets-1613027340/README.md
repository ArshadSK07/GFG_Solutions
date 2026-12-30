# Subsets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of distinct positive integers, your task is to find all its subsets.

 **Note:** You can return the subsets in any order, the driver code will print them in sorted order.

 **Examples:** 

```
Input: arr[] = [1, 2, 3]
Output: [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
Explanation: 
The subsets of [1, 2, 3] in lexicographical order are:
[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]
``` ```
Input: arr[] = [2, 4]
Output: [[], [2], [2, 4], [4]]
Explanation:
The subsets of [2, 4] in lexicographical order are:
[], [2], [2, 4], [4]
```
 **Constraints :** 
1 ≤ arr.size() ≤ 10
1 ≤ arr[i] ≤ 103

## Solution

**Language:** Java  
**Runtime:** 0.67 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T07:12:47.564Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/subsets-1613027340/1)