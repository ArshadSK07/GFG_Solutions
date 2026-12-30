# Generate Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a number **n**, return all the combinations of balanced parentheses of length n. **Note:** A sequence of parentheses is **balanced** if every opening bracket has a corresponding closing bracket in the **correct order**. For example, "(())", "()()", and "(()())" are balanced, whereas ")()(", "))((", and "()))" are not.

 **Examples:** 

```
Input: n = 6
Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
Explanation: These are the only possible valid balanced parentheses.
``` ```
Input: n = 4
Output: ["(())", "()()"]
Explanation: These are the only possible valid balanced parentheses.
```
 **Constraints:** 1 ≤ n ≤ 16
n % 2 == 0

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T05:12:43.051Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/generate-all-possible-parentheses/1)