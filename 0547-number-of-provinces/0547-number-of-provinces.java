class Solution {

    public static void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean vis[])
    {
        vis[node]=true;
        for(Integer i:adj.get(node))
        {
            if(vis[i]==false)
            {
                dfs(i,adj,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;

        ArrayList<ArrayList<Integer>> adjList=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adjList.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(isConnected[i][j]==1)
                {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }

        boolean vis[]=new boolean [n];
        int count=0;

        for(int i=0;i<n;i++)
        {
            if(!vis[i])
            {
                count++;
                dfs(i,adjList,vis);
            }
        }
        return count;
    }
}