class Solution {
    public boolean isValid(String s) {
        if(s.length()%2!=0) return false;
        Stack<Character> st= new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='}'||c==')'||c==']'){
                if(st.isEmpty()||!isMatch(st.pop(),c)){
                    return false;
                }
            }else{
                st.push(c);
            }
        }
        if(st.isEmpty()) return true;
        else return false;
    }
    public boolean isMatch(char open,char close){
        return ( open=='{' && close=='}' || open=='(' && close==')' || open=='[' && close==']');
    }
}