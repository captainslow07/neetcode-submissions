class Solution {
    boolean cycle=false;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        cycle=false;
        // Base case
        if (prerequisites.length == 0) return true;
        if (numCourses == 1 &&prerequisites.length == 0) return true;

        int[][] graph = constructGraph(numCourses, prerequisites);
        int[] visited = new int[numCourses];

        for(int i=0; i<numCourses; i++) {
            if (visited[i] == 0) {
                dfs(i, graph, visited);
            }
            if (cycle) {
                break;
            }
        }
        return !cycle;
    }

    private int[][] constructGraph(int numNodes, int[][] branches) {
        int[][] graph = new int[numNodes][numNodes];
        for(int i=0; i<branches.length; i++) {
            graph[branches[i][1]][branches[i][0]]=1;
        }
        return graph;
    }

    private void dfs(int node, int[][] graph, int[] visited) {
        if (visited[node] == 1) {
            cycle=true;
            return;
        }
        if (visited[node] == 2) {
            return;
        }
        visited[node] = 1;
        for(int i=0; i<graph[node].length; i++) {
            if (graph[node][i] == 1) {
                dfs(i, graph, visited);
            }
        }
        visited[node]=2;
    }
}
