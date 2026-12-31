class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stk=new Stack<>();
        for(String s:operations){
            if(s.matches("-?[0-9]+")){
                int num=Integer.parseInt(s);
                stk.push(num);
            }else if(s.equals("+")){
                if(stk.isEmpty()) continue;
                else{
                int num1=stk.pop();
                int num2=stk.peek();
                stk.push(num1);
                stk.push(num1+num2);
                }
            }else if(s.equals("C")){
                 if(stk.isEmpty()) continue;
                 else stk.pop();
            }else if(s.equals("D")){
                 if(stk.isEmpty()) continue;
                 else stk.push(stk.peek()*2);
            }
        }
        int sum=0;
        while(!stk.isEmpty()){
            sum+=stk.pop();
        }
        return sum;
    }
}