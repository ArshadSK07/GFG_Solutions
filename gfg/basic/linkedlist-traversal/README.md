# Print Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a linked list that contains integer elements. Iterate through the given list and print its elements separated by a space.

 **Examples:** 

```
Input:

Output: 1 2 3 4
Explanation: Iterating through the linked list prints 1, 2, 3, and 4.
```

```
Input:

Output: 2 7 10 9 8 
Explanation: Iterating through the linked list prints 2, 7, 10, 9 and 8.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T02:05:32.513Z  

```java
/*
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}
*/

class Solution {
    void printList(Node head) {
        // code here
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/linkedlist-traversal/1)