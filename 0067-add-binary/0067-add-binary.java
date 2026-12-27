class Solution {
    public String addBinary(String a, String b) {
        StringBuilder res = new StringBuilder();

        int carry=0;
        int i=a.length()-1;
        int j=b.length()-1;

        while(i>=0 || j>=0 || carry>0){

            if(i>=0) carry += (a.charAt(i--) - '0');
            if(j>=0) carry += (b.charAt(j--) - '0');
            char ch = (char)(carry%2 + '0');
            res.append(ch);
            carry=carry/2;
        }
        return res.reverse().toString();

    }
}