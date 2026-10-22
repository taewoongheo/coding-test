// 그래프? 전부 연결시켜놓고, 중심 노드를 제외하고 재방문없이 전부 탐색할 수 있으면 순위 확정
// 또는 인접노드의 순위가 모두 정해져있으면 순위 확정
//  인접 노드의 순위가 모두 정해져있지 않으면 순위를 확정할 수 없음
// 이때 방향도 넣어야됨. 자신보다 위인지 아래인지
//  자신보다 아래 방향으로 조사하는데, 해당 방향으로 모두 조사할 수 없으면 순위 확정 불가
//  예를 들어 4의 경우 3, 2 를 low 방향으로 조사. 이때 2의 high 방향으로 1 이 있기 때문에 순위 확정 불가
//      3의 경우도 마찬가지
//      5의 경우는 high 방향으로 2 를 조사, 2의 high 방향으로 1, 3, 4 가 있기 때문에 순위 확정 가능
// low, high 조사 시엔 동일한 방향으로만 조사, dfs, low+high==n-1 이면 됨

import java.util.*;

class Node {
    int number;
    List<Integer> high;
    List<Integer> low;
    
    Node(int number) {
        this.number = number;
        this.high = new ArrayList<>();
        this.low = new ArrayList<>();
    }
    
    @Override 
    public String toString() {
        return "{ Node: " + number + ", high: " + high + ", low: " + low + " }";
    }
}

class Solution {
    public int solution(int n, int[][] results) {
        Map<Integer, Node> map = new HashMap<>();
        
        for (int i = 1; i <= n; i++) {
            map.put(i, new Node(i));
        }
        
        for (int i = 0; i < results.length; i++) {
            int[] result = results[i];
            
            map.get(result[0]).low.add(result[1]);
            map.get(result[1]).high.add(result[0]);
        }
        
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            // System.out.println(map.get(i));
            int low = dfs(i, map, "low");
            int high = dfs(i, map, "high");
            
            if (low + high == n - 1) ans++;
        }
        
        return ans;
    }
    
    public int dfs(int start, Map<Integer, Node> map, String dir) {
        int cnt = 0;
        
        Deque<Integer> stack = new ArrayDeque<>();
        Set<Integer> visit = new HashSet<>();
        
        stack.push(start);
        visit.add(start);
        
        while (!stack.isEmpty()) {
            int pop = stack.pop();
            cnt++;
            
            List<Integer> neighbors = dir.equals("low") ? map.get(pop).low : map.get(pop).high;
            
            for (int i = 0; i < neighbors.size(); i++) {
                int neighbor = neighbors.get(i);
                if (visit.contains(neighbor)) continue;
                
                stack.push(neighbor);
                visit.add(neighbor);
            }
        }
        
        return cnt - 1;
    }
}
