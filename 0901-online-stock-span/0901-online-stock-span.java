class StockSpanner {
     
  Stack<int[]> stack ;
    public StockSpanner() {
        stack = new Stack<>();

        
    }
    
    public int next(int price) {
         int count = 1;

         if(stack.isEmpty()){
            stack.push(new int[]{price,count});
            return 1;
         }

         while(!stack.isEmpty()){
             
             if(stack.peek()[0] <= price ){
                count +=stack.peek()[1];
                stack.pop();
             }
             else{
               break;
             }

         }


        stack.push(new int[]{price,count});
       

       return count;

    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */

 // 1 --> 1
 // 2 --> 1
 // 3 --> 2
 // 4 --> 2
 // 5 --> 4