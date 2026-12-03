import java.util.*;

public class Main {

    // 1. Максимальная площадь острова
    static int maxArea(int[][] grid) {
        int max = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    int area = island(grid, i, j);
                    max = Math.max(max, area);
                }
            }
        }

        return max;
    }

    static int island(int[][] grid, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length ||
                j >= grid[0].length || grid[i][j] == 0) {
            return 0;
        }

        grid[i][j] = 0;

        return 1 + island(grid, i + 1, j)
                + island(grid, i - 1, j)
                + island(grid, i, j + 1)
                + island(grid, i, j - 1);
    }


    // 2. Гниющие апельсины
    static int oranges(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            time++;

            for (int k = 0; k < size; k++) {
                int[] p = q.poll();

                for (int d = 0; d < 4; d++) {
                    int x = p[0] + dx[d];
                    int y = p[1] + dy[d];

                    if (x >= 0 && y >= 0 && x < m && y < n
                            && grid[x][y] == 1) {
                        grid[x][y] = 2;
                        fresh--;
                        q.add(new int[]{x, y});
                    }
                }
            }
        }

        return fresh == 0 ? time : -1;
    }


    // 3. Подъём по лестнице
    static int stairs(int n) {
        if (n <= 2) return n;

        int a = 1;
        int b = 2;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }


    // 4. Количество палиндромных подстрок
    static int palindromes(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            int l = i;
            int r = i;

            while (l >= 0 && r < s.length()
                    && s.charAt(l) == s.charAt(r)) {
                count++;
                l--;
                r++;
            }

            l = i;
            r = i + 1;

            while (l >= 0 && r < s.length()
                    && s.charAt(l) == s.charAt(r)) {
                count++;
                l--;
                r++;
            }
        }

        return count;
    }


    // 5. Взрыв шариков
    static int balloons(int[] nums) {
        int n = nums.length;

        int[] a = new int[n + 2];
        a[0] = 1;
        a[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            a[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        for (int len = 2; len <= n + 1; len++) {
            for (int l = 0; l + len <= n + 1; l++) {
                int r = l + len;

                for (int k = l + 1; k < r; k++) {
                    int coins = dp[l][k] + dp[k][r]
                            + a[l] * a[k] * a[r];

                    dp[l][r] = Math.max(dp[l][r], coins);
                }
            }
        }

        return dp[0][n + 1];
    }


    // Проверка всех задач
    public static void main(String[] args) {

        int[][] grid1 = {
                {0, 0, 1, 0},
                {1, 1, 1, 0},
                {0, 1, 0, 0}
        };

        System.out.println("1. Площадь острова: " +
                maxArea(grid1));


        int[][] grid2 = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };

        System.out.println("2. Гниющие апельсины: " +
                oranges(grid2));


        System.out.println("3. Лестница: " +
                stairs(5));


        System.out.println("4. Палиндромы: " +
                palindromes("aaa"));


        int[] nums = {3, 1, 5, 8};

        System.out.println("5. Шарики: " +
                balloons(nums));
    }
}

