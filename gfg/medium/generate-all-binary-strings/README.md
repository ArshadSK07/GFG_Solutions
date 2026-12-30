# Generate All Binary

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n**. You need to generate all the binary strings of n characters representing bits.

 **Note:** Return the strings in  ascending order.

 **Examples:** 

```
Input: n = 2
Output: [00, 01, 10, 11]
Explanation: As each position can be either 0 or 1, the total possible combinations are 4.
``` ```
Input: n = 3
Output: [000, 001, 010, 011, 100, 101, 110, 111]
Explanation: As each position can be either 0 or 1, the total possible combinations are 8.
```

## Solution

**Language:** Java  
**Runtime:** 0.57 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T04:39:49.937Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/generate-all-binary-strings/1)