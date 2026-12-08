# Sort Llinked List of 0s, 1s and 2s

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a linked list where nodes can contain values  **0s**,  **1s,**  and  **2s** only. Your task is to rearrange the list so that all  **0s**  appear at the beginning, followed by all  **1s**, and all  **2s**  are placed at the end.

 **Examples:** 

```
Input: head = 1 → 2 → 2 → 1 → 2 → 0 → 2 → 2
   
Output: 0 → 1 → 1 → 2 → 2 → 2 → 2 → 2
Explanation: All the 0s are segregated to the left end of the linked list, 2s to the right end of the list, and 1s in between. The final list will be:
   
```

```
Input: head = 2 → 2 → 0 → 1
   
Output: 0 → 1 → 2 → 2
Explanation: After arranging all the 0s, 1s and 2s in the given format, the output will be:
   
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T01:26:21.984Z  

```java
/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        // code here
        if(head==null || head.next==null) return head;
        Node temp = head;
        Node zerohead=new Node(-1);
        Node onehead = new Node (-1);
        Node twohead= new Node(-1);
        Node zero=zerohead,one=onehead,two=twohead;
        while(temp!=null){
            if(temp.data==0){
                zero.next=temp;
                zero=temp;
            }else if(temp.data==1){
                one.next=temp;
                one=temp;
            }else{
                two.next=temp;
                two=temp;
            }
            temp=temp.next;
        }
        zero.next=onehead.next==null?twohead.next:onehead.next;
        one.next=twohead.next;
        two.next=null;
        return zerohead.next;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/given-a-linked-list-of-0s-1s-and-2s-sort-it/1)