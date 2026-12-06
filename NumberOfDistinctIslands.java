class Solution {
    
    // We will traverse every island using DFS.

    // For every island, we will take its first encountered cell as the base cell.

    // For every cell in that island, subtract the base coordinates
    // and store the relative coordinates in an ArrayList.

    // This makes the coordinates independent of the actual position of the island.

    // We will follow the same order of traversal using the dirs array
    // so that identical island shapes produce the same coordinate sequence.

    // Store each island's ArrayList in a HashSet.
    // HashSet automatically handles duplicate ArrayLists based on their contents.

    // If an island has a shape already present in the HashSet,
    // it will not be added again.

    // Finally, the size of the HashSet gives us the number of distinct islands.
    
    // Island 1:
    // Base element = (0,0)
    // ArrayList = [(0,0), (0,1), (1,0), (2,0)]

    // Island 2:
    // Base element = (1,2)
    // ArrayList = [(0,0), (0,1), (1,0), (2,0)]

    // Both islands produce the same ArrayList because
    // we subtract the base element's coordinates from every island element.

    // HashSet identifies these ArrayLists as duplicates
    // and stores only one copy.

    void dfs(int i, int j, int baseRow, int baseCol,
             ArrayList<String> grid, boolean vis[][],
             ArrayList<String> list) {

        vis[i][j] = true;

        // Store coordinates relative to the base cell
        list.add((i - baseRow) + "," + (j - baseCol));

        int dirs[][] = {{1,0}, {0,1}, {-1,0}, {0,-1}};

        for(int dir[] : dirs) {
            int nx = i + dir[0];
            int ny = j + dir[1];

            if(nx >= 0 && ny >= 0 &&
               nx < grid.size() && ny < grid.get(0).length() &&
               grid.get(nx).charAt(ny) == 'L' &&
               vis[nx][ny] == false) {

                dfs(nx, ny, baseRow, baseCol, grid, vis, list);
            }
        }
    }

    public int distinctIslands(ArrayList<String> grid) {

        int n = grid.size();
        int m = grid.get(0).length();

        boolean vis[][] = new boolean[n][m];

        HashSet<ArrayList<String>> set = new HashSet<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid.get(i).charAt(j) == 'L' && vis[i][j] == false) {

                    ArrayList<String> list = new ArrayList<>();

                    dfs(i, j, i, j, grid, vis, list);

                    set.add(list);
                }
            }
        }

        return set.size();
    }
}