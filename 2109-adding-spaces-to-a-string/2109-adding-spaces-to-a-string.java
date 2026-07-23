class Solution {
    public String addSpaces(String s, int[] spaces) {
        

        StringBuilder sb = new StringBuilder();

        int spcIdx=0;
        for(int i=0;i<s.length();i++)
        {
            if(spcIdx<spaces.length && i==spaces[spcIdx])
            {
                sb.append(' ');
                sb.append(s.charAt(i));
                spcIdx++;
            }else
            {
            sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}