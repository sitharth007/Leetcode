class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < s.length();i++){
            if(i%2 != 0){
            char ch = shift(s.charAt(i - 1) , s.charAt(i));
            sb.append(ch);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }

    static char shift(char c , char d){
        return (char)(c + (d - '0'));
        
    }
}