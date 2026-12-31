# Factorials Less than or Equal to n

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, return the list of all factorial numbers less than or equal to n, in increasing order. A factorial number is the factorial of a positive integer, such as 1, 2, 6, 24 and 120.

 **Examples:** 

```
Input: n = 3
Output: 1 2
Explanation: The factorial numbers 1 and 2 are at most 3, but the next one, 6, is greater than 3.
``` ```
Input: n = 6
Output: 1 2 6
Explanation: The factorial numbers 1, 2 and 6 are at most 6, but the next one, 24, is greater than 6.
```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T04:39:44.073Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-all-factorial-numbers-less-than-or-equal-to-n3548/1)