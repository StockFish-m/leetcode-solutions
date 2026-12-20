class Solution {
    public boolean isValid(String s) {
        // String prev;
        // do{
        //     prev = s;
        //    s =  s.replace("()","").replace("{}","").replace("[]","");
        // }
        //     while(!s.equals(prev));
        //   return s.isEmpty();
        Deque<Character> stack = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if( c == '(' || c == '{' || c == '[' )
            stack.push(c);
            else {
                if(stack.isEmpty()){ return false;}
                 char d = stack.pop();
                      if( (c == ')' && d != '(') || (c == ']' && d != '[') || (c == '}' && d != '{') ) 
                        return false;
                   }   
                 }
        
            return stack.isEmpty();
}
    }

