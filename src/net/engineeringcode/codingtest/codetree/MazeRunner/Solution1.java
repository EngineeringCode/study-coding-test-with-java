package net.engineeringcode.codingtest.codetree.MazeRunner;
import java.util.*;

/*
 * 코드트리 > 	메이즈 러너
 * 문제주소: https://codetree.ai/training-field/frequent-problems/problems/maze-runner/
 * 작성자: 공학코드(engineeringcode93@gmail.com)
 * 참고문서: https://colorscripter.com/s/OOPBE7p
 *        https://www.youtube.com/watch?v=y_O79inM9C4
 * 
 * 회전하는 부분이 모든 것에 영향을 주기 때문에 배열에 모든 것을 표현하는 방법을 잘 구성하는 것이 중요하다.
 *  
 */

public class Solution1{
	static int N, M, K;
	static int[][] map;
	static int minimumDistance = Integer.MAX_VALUE;
	static int currentTime = 0;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static int squareX = 0;
	static int squareY = 0;
	static int squareSize = 0;
	
	static class Location {
		public int x;
		public int y;
		public LinkedList<Location> route = new LinkedList<>();
		
		Location(int x, int y){
			this.x = x;
			this.y = y;
		}
		
		Location(int x, int y, LinkedList<Location> route) {
			this.x = x;
			this.y = y;
			this.route = route;
		}
	}
	
	public static void main(String args[]) throws Exception
	{
		//Scanner sc = new Scanner(System.in);
		
		Scanner sc = new Scanner("5 3 8\r\n"
				+ "0 0 0 0 1\r\n"
				+ "9 2 2 0 0\r\n"
				+ "0 1 0 1 0\r\n"
				+ "0 0 0 1 0\r\n"
				+ "0 0 0 0 0\r\n"
				+ "1 3\r\n"
				+ "3 1\r\n"
				+ "3 5\r\n"
				+ "3 3");
		
		N = sc.nextInt();
		M = sc.nextInt();
		K = sc.nextInt();
		
		map = new int[N][N];
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				map[i][j] = sc.nextInt();
			}
		}
		
		// 플레이어 수는 음수로 표현한다.
		for(int i=0; i<M; i++) {
			map[sc.nextInt()-1][sc.nextInt()-1]--;
		}
		
		// 내구도가 10이면 출구이다.
		map[sc.nextInt()][sc.nextInt()] = 10;
		
		System.out.println(simulation());
	}
	
	static int simulation() {
		while(!isFinished()) {
			movePlayers();
		}

		return 0;
	}
	
	static void movePlayers() {
		for(int x=0; x<N; x++) {
			for(int y=0; y<N; y++) {
				if(map[x][y] < 0) {
					printArray(map);
					
					LinkedList<Location> queue = new LinkedList<>();
					LinkedList<Location> route = new LinkedList<>();
					boolean[][] visited = new boolean[N][N];
					
					Location loc = new Location(x, y, route);
					queue.add(loc);
										
					while(!queue.isEmpty()) {
						Location currentLoc = queue.poll();
						visited[currentLoc.x][currentLoc.y] = true;
						
						for(int n=0; n<4; n++) {	
							int nx = x+dx[n];
							int ny = y+dy[n];
							
							if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
								continue;
							}
							
							if(map[nx][ny] == 10) {
								map[x][y] = 0;
								break;
							}
							
							if(map[nx][ny] <= 0) {
								map[nx][ny] -= map[x][y];
								map[x][y] = 0;
								visited[nx][ny] = true;

								LinkedList<Location> nextRoot = (LinkedList<Location>) loc.route.clone();
								nextRoot.add(new Location(nx, ny));
								queue.add(new Location(nx, ny, nextRoot));
							}
						}
					}
				}
			}
		}
	}
	
	static Location findExit() {
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(map[i][j] == 10) {
					return new Location(i, j);
				}
			}
		}
		return null;
	}
	
	static void rotate() {

	}
	
	static void findSquare() {
		
	}
	
	static boolean isFinished() {
		if(currentTime >= K) {
			return true;
		}
		
		int remainPlayerCount = 0;
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(map[i][j] < 0) {
					remainPlayerCount += Math.abs(map[i][j]);
				}
				
				if(remainPlayerCount > 1) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	static void printArray(int[][] arr) {
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[0].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
	}
}