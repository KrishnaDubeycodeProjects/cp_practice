package Leetcode.Contest;

class Mze {
    public static void main(String[] args) {
        System.out.println(maxPathScore(new int[][]{{0, 1}, {2, 0}},1));
    }
    public static int maxPathScore(int[][] grid, int k) {
        return maze(0, 0, grid, k, 0);
    }

  static  int maze(int r, int c, int[][] grid, int k, int count) {
        if (r == grid.length - 1 && c == grid[0].length - 1) {
            if (grid[r][c] > 0) {
                k--;
                count += grid[r][c];
            }
            return (k > -1) ? count : -1;

        }
        if (k < 0) {
            return -1;
        }
        int p = Integer.MIN_VALUE;
        int l = Integer.MIN_VALUE;

        if (r < grid.length - 1 && grid[r][c] > 0) p = Math.max(p, maze(r + 1, c, grid, k - 1, count + grid[r][c]));
        if (c < grid[0].length - 1 && grid[r][c] > 0) p = Math.max(p, maze(r, c + 1, grid, k - 1, count + grid[r][c]));

        if (r < grid.length - 1 && grid[r][c] == 0) l = Math.max(l, maze(r + 1, c, grid, k, count));
        if (c < grid[0].length - 1 && grid[r][c] == 0) l = Math.max(l, maze(r, c + 1, grid, k, count));

        return Math.max(p, l);
    }
}