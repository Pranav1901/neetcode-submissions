class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i = 0;i<n;i++)adjList.add(new ArrayList<>());
        for(int[] e :edges){
            int x = e[0];
            int y = e[1];
            adjList.get(x).add(y);
            adjList.get(y).add(x);
        }
        boolean[] visited = new boolean[n];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {0,-1});
        visited[0]=true;
        while(q.size()>0){
            int[] temp = q.poll();
            int node = temp[0];
            int parent = temp[1];
            for(int adjNode : adjList.get(node)){
                if(!visited[adjNode]){
                    visited[adjNode]=true;
                    q.add(new int[]{adjNode,node});
                }
                else if(parent != adjNode){
                    return false;
                }
            }
        }
        for(boolean v : visited){
            if(!v)return false;
        }
        return true;
    }
}
/**
  4
  |
0-1-2-3
  |___|

*/
