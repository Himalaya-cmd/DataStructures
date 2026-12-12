class MinStack {    
    node head;
    public void push(int value) {
        if(head==null){
            head = new node(value,null,value);
        }else{
            head = new node(value,head,Math.min(value,head.min));
        }
    }
    
    public void pop() {
        head = head.next;
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return head.min;
    }
}
class node{
    int val,min;
    node next;
    node(int val,node next, int min){
        this.val = val;
        this.next = next;
        this.min = min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */