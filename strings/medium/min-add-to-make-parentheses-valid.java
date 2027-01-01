class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int addsReq = 0;
        for(int i = 0;i < s.length(); i++){
            char c = s.charAt(i);

            if(c == '('){
                open++;
            }
            if(c == ')'){
                if(open > 0){
                    open--;
                }else{
                    addsReq++;
                }
            }
        }

        return addsReq + open;
    }
}
