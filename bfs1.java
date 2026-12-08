import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
public class bfs1 {
    static int[] diff = {0,1,0,-1,0};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        sc.nextLine();
        char[][] grid = new char[R][C];
        int rr = 0,rc = 0,cr = 0,cc =0;
        for(int i = 0; i < R; i++) {
            String s = sc.nextLine();
            int j = 0;
            for(char ch : s.toCharArray()) {
                if(ch == ' ') {
                    grid[i][j++] = ch;
                }
                if(ch == 'R') {
                    rr = i; rc = j;
                }
                if(ch == 'C') {
                    cr = i; cc = j;
                }
            }
        }
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{rr,rc,0});
        grid[rr][rc] = 1;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                int steps = curr[2];
                if(r == cr && c == cc) {
                    System.out.println(steps);
                    return;
                }
                for(int k = 0; k < 4; k++) {
                    int ar = r + diff[k];
                    int ac = c + diff[k+1];
                    if(ar >= 0 && ar < R && ac >= 0 && ac < C && grid[ar][ac] != 1) {
                        grid[ar][ac] = 0;
                        q.add(new int[]{ar,ac,steps + 1});
                    }
                } 
            }
        }
        System.out.println(-1);
        sc.close();
    }
}
