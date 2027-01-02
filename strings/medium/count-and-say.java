class Solution {
    private String buildNextTerm(String curr){
        StringBuilder next = new StringBuilder();

        int index = 0;

        while(index < curr.length()){
            char digit = curr.charAt(index);

            int count = 0;

            while(index < curr.length() && curr.charAt(index) == digit){
                count++;
                index++;
            }

            next.append(count).append(digit);
        }

        return next.toString();
    }
    public String countAndSay(int n) {
        if(n == 1){
            return "1";
        }

        String prev = countAndSay(n - 1);
        return buildNextTerm(prev);
    }
}
