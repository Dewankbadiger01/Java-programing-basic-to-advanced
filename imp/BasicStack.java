import java.util.*;
public class BasicStack {
    static void printmiddlestackvalue(Deque<Integer> stack,int size ,int count){
        //base case
        if(count==size/2){
            int middle=stack.peek();
            System.out.println("Middle Element from stack is :"+middle);
            return;
        }
        int temp=stack.pop();
        count++;
        printmiddlestackvalue(stack,size,count);
                stack.push(temp); 


    } 
    public static void main(String[] args){
        Deque<Integer> stack = new ArrayDeque<>();
       stack.push(10);
       stack.push(20);  
       stack.push(30);
       int count=0;
       int size=stack.size();
       printmiddlestackvalue(stack,size,count);

    }
}

