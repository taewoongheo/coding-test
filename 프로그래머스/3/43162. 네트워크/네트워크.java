import java.util.*;

class Solution {
    public int solution(int n, int[][] computers) {
        
        Set<Integer> visit = new HashSet<>();
        
        int ans = 0;
        for (int i = 0; i < computers.length; i++) {
            
            if (visit.contains(i)) continue;
            
            dfs(i, visit, computers);
            ans++;
        }
        
        return ans;
    }
    
    public void dfs(int start, Set<Integer> visit, int[][] computers) {
        visit.add(start);
        
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        
        while (!stack.isEmpty()) {
            int node = stack.pop();
            for (int i = 0; i < computers[node].length; i++) {
                if (i == node || computers[node][i] == 0 || visit.contains(i)) continue;
                
                stack.push(i);
                visit.add(i);
            }
        }
    }
}
