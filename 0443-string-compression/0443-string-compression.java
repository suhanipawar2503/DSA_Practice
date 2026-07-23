class Solution {
    public int compress(char[] chars) {

       int index=0;
       int i=0;
       while(i<chars.length)
       {
        char curr =chars[i];
        int count=0;
            while(i<chars.length && chars[i]==curr)
            {
                count++;
                i++;
            }
            chars[index]=curr;
            index++;
            if(count>1)
            {
               String str = Integer.toString(count);
                for(char x : str.toCharArray())
                {
                    chars[index] = x;
                    index++;
                }
                
            }
        
       }

       return index;
        
    }
}