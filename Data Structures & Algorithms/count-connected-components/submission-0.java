class Solution {
    public int countComponents(int n, int[][] edges) {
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
        int count = 0;
        for(int i = 0 ;i<n;i++){
            if(!visited[i]){
                q.add(new int[] {i,-1});
                visited[i]=true;
                count++;
                while(q.size()>0){
                    int[] temp = q.poll();
                    int node = temp[0];
                    int parent = temp[1];
                    for(int adjNode : adjList.get(node)){
                        if(!visited[adjNode]){
                           visited[adjNode]=true;
                           q.add(new int[]{adjNode,node});
                        }
                    }
                }
            }
        }
        return count;
    }
}

