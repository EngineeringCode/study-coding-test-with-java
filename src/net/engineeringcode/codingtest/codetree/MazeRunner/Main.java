package net.engineeringcode.codingtest.codetree.MazeRunner;
import java.util.*;

/*
 * 코드트리 > 	메이즈 러너
 * 문제주소: https://codetree.ai/training-field/frequent-problems/problems/maze-runner/
 * 작성자: 공학코드(engineeringcode93@gmail.com)
 *
 * 제출용 소스코드
 *
 */

public class Main{
	static final int EXIT = 10;

	static int N, M, K;
	static int[][] map;
	static int currentTime = 0;
	static int remainPlayerCount;
	static int totalDistance = 0;
	static Location exit;

	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

	static int squareX = 0;
	static int squareY = 0;
	static int squareSize = 0;

	static class Location {
		public int x;
		public int y;

		Location(int x, int y){
			this.x = x;
			this.y = y;
		}
	}

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);

		N = sc.nextInt();
		M = sc.nextInt();
		K = sc.nextInt();

		map = new int[N][N];
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				map[i][j] = sc.nextInt();
			}
		}

		remainPlayerCount = M;
		for(int i=0; i<M; i++) {
			map[sc.nextInt()-1][sc.nextInt()-1]--;
		}

		map[sc.nextInt()-1][sc.nextInt()-1] = EXIT;
		exit = findExit();

		simulation();

		System.out.println(totalDistance);
		System.out.println((exit.x+1) + " " + (exit.y+1));
	}

	static void simulation() {
		while(!isFinished()) {
			movePlayers();

			if(remainPlayerCount == 0) {
				break;
			}

			findSquare();
			rotate();
			currentTime++;
		}
	}

	static void movePlayers() {
		int[][] nextMap = new int[N][N];

		for(int x=0; x<N; x++) {
			for(int y=0; y<N; y++) {
				if(map[x][y] > 0) {
					nextMap[x][y] = map[x][y];
				}
			}
		}

		for(int x=0; x<N; x++) {
			for(int y=0; y<N; y++) {
				if(map[x][y] >= 0) {
					continue;
				}

				int playerCount = -map[x][y];
				Location next = getNextLocation(x, y);

				if(next == null) {
					nextMap[x][y] -= playerCount;
					continue;
				}

				totalDistance += playerCount;

				if(map[next.x][next.y] == EXIT) {
					remainPlayerCount -= playerCount;
				} else {
					nextMap[next.x][next.y] -= playerCount;
				}
			}
		}

		map = nextMap;
	}

	static Location getNextLocation(int x, int y) {
		int currentDistance = getDistance(x, y, exit.x, exit.y);

		for(int n=0; n<4; n++) {
			int nx = x+dx[n];
			int ny = y+dy[n];

			if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
				continue;
			}

			if(map[nx][ny] > 0 && map[nx][ny] != EXIT) {
				continue;
			}

			if(getDistance(nx, ny, exit.x, exit.y) < currentDistance) {
				return new Location(nx, ny);
			}
		}

		return null;
	}

	static int getDistance(int x1, int y1, int x2, int y2) {
		return Math.abs(x1-x2)+Math.abs(y1-y2);
	}

	static Location findExit() {
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(map[i][j] == EXIT) {
					return new Location(i, j);
				}
			}
		}
		return null;
	}

	static void findSquare() {
		for(int size=2; size<=N; size++) {
			for(int x=0; x+size<=N; x++) {
				for(int y=0; y+size<=N; y++) {
					if(hasExitAndPlayer(x, y, size)) {
						squareX = x;
						squareY = y;
						squareSize = size;
						return;
					}
				}
			}
		}
	}

	static boolean hasExitAndPlayer(int startX, int startY, int size) {
		boolean hasExit = false;
		boolean hasPlayer = false;

		for(int x=startX; x<startX+size; x++) {
			for(int y=startY; y<startY+size; y++) {
				if(map[x][y] == EXIT) {
					hasExit = true;
				} else if(map[x][y] < 0) {
					hasPlayer = true;
				}
			}
		}

		return hasExit && hasPlayer;
	}

	static void rotate() {
		int[][] rotated = new int[squareSize][squareSize];

		for(int i=0; i<squareSize; i++) {
			for(int j=0; j<squareSize; j++) {
				int value = map[squareX+i][squareY+j];

				if(value > 0 && value != EXIT) {
					value--;
				}

				rotated[j][squareSize-1-i] = value;
			}
		}

		for(int i=0; i<squareSize; i++) {
			for(int j=0; j<squareSize; j++) {
				map[squareX+i][squareY+j] = rotated[i][j];
			}
		}

		exit = findExit();
	}

	static boolean isFinished() {
		return currentTime >= K || remainPlayerCount == 0;
	}
}
