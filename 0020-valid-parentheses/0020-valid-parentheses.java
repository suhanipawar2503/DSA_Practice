class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        int n=s.length();
         if (n%2 != 0) return false;

        for(int i=0;i<n;i++){

            if(s.charAt(i)=='(' || s.charAt(i)=='[' || s.charAt(i)=='{')
            {
                stack.push(s.charAt(i));
            }
            else if((!stack.isEmpty() &&  ((s.charAt(i)=='}' && stack.peek()=='{') || (s.charAt(i)==')' && stack.peek()=='(') || 
            (s.charAt(i)==']' && stack.peek()=='['))))
            {

                stack.pop();
            }
            else{
                return false;
            }
        }

        if(stack.isEmpty())
        {
            return true;
        }

        return false;
        
    }
}