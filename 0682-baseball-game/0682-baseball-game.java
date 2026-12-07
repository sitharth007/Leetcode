class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st = new Stack<>();
        
        for(int i=0;i<op.length;i++){
            
            if(op[i].equals("+")){
                int last1 = st.pop();
                int last2 = st.pop();

                st.push(last2);
                st.push(last1);
                st.push(last1 + last2);
            }
            else if(op[i].equals("D")){
                st.push(2*st.peek());
            }
            else if(op[i].equals("C")){
                st.pop();
            }
            else if(op[i]!="C" || op[i]!="D" || op[i]!="+"){
                Integer temp = Integer.valueOf(op[i]);
                st.push(temp);
            }
        }
        int res = 0;
        while(!st.isEmpty()){
            res += st.pop();
        }
        
        return res;
    }
}