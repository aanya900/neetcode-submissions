class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack<>();
        for(int i = 0; i < operations.length; i++){
            if(operations[i].equals("C")){
                s.pop();
            }
            else if(operations[i].equals("D")){
                s.push(2 * s.peek());
            }
            else if(operations[i].equals("+")){
                int x = s.pop();
                int y = s.pop();
                s.push(y);
                s.push(x);
                s.push(x + y);
            }
            else{
                s.push(Integer.parseInt(operations[i]));
            }
        }
        int sum = 0;
        for(int st : s){
            sum += st;
        }
        return sum;
    }
}