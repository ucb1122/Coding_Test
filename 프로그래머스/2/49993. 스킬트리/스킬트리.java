import java.util.*;

class Solution {
    
    public int solution(String skill, String[] skill_trees) { 
        
        int count = 0;
        
        for(int i = 0; i < skill_trees.length; i++) {
            int pos = 0;
            String str = skill_trees[i];
            // 0 "BACDE"
            for(int j = 0; j < skill.length(); j++) {
                
                char ch = skill.charAt(j); // 0 C 1 B
                int idx = str.indexOf(ch);
                
                if(idx == -1) {
                    // 0 str.indexOf(ch) 2, 1 0
                    pos = str.length();
                    continue;
                }            
                
                if(idx < pos) {
                    pos = -1;
                    break;
                }
                pos = idx + 1; // 0 2
            }
            if(pos != -1) {
                count++;
            }
        } 
        return count;
    }
}