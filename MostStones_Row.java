public class MostStones_Row {
    public static int removeStones(int[][] stones){
        int n = stones.length;
        boolean[] visited = new boolean[n];
        int groups = 0;
        for(int i = 0; i < stones.length; i++){
            if(visited[i] == true)continue;
            dfs(stones, i, visited);
            groups++;
        }
        return n-groups;

    }
    private static void dfs(int[][] stones, int index, boolean[] visited){
        visited[index] = true;
        for(int i = 0; i < stones.length; i++){
            int row = stones[index][0];
            int col = stones[index][1];
            if(visited[i] == false && (stones[i][0] == row || stones[i][1] == col)){
                dfs(stones, i, visited);
            }
        }
    }
    public static void main(String[] args){
        int[][] stones = {{0,0}, {0,2}, {1,1}, {2,0}, {2,2}};
        System.out.println(removeStones(stones));
    }
}
