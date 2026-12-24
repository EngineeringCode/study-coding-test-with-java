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
 * 배열 하나(map)에 벽, 참가자, 출구를 모두 표현하면 회전할 때 배열 하나만 돌리면 된다.
 *   0      : 빈 칸
 *   1 ~ 9  : 벽의 내구도
 *   10     : 출구
 *   음수   : 그 칸에 있는 참가자 수 (-2 이면 2명)
 *
 * 참가자는 출구에 가까워지는 칸으로만 한 칸씩 움직이므로 너비 우선 탐색(BFS)은 필요하지 않다.
 */

public class Solution1{
	static final int EXIT = 10;

	static int N, M, K;
	static int[][] map;
	static int currentTime = 0;
	static int remainPlayerCount;
	static int totalDistance = 0;
	static Location exit;

	// 움직일 수 있는 칸이 둘 이상이면 상하로 움직이는 것을 우선하므로 상, 하, 좌, 우 순서로 둔다.
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

	// 회전할 정사각형의 왼쪽 위 좌표와 한 변의 길이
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

		// 참가자 수는 음수로 표현한다. 입력 좌표는 1부터 시작하므로 1을 뺀다.
		remainPlayerCount = M;
		for(int i=0; i<M; i++) {
			map[sc.nextInt()-1][sc.nextInt()-1]--;
		}

		// 값이 10이면 출구이다.
		map[sc.nextInt()-1][sc.nextInt()-1] = EXIT;
		exit = findExit();

		simulation();

		System.out.println(totalDistance);
		System.out.println((exit.x+1) + " " + (exit.y+1));
	}

	static void simulation() {
		while(!isFinished()) {
			movePlayers();
			//printArray(map);

			// 모두 탈출하면 게임이 바로 끝나므로 미로를 회전하지 않는다.
			if(remainPlayerCount == 0) {
				break;
			}

			findSquare();
			rotate();
			//printArray(map);
			currentTime++;
		}
	}

	/*
	 * 모든 참가자는 동시에 움직인다.
	 * 움직인 결과를 새 배열에 적어야 이미 움직인 참가자를 같은 시간에 한 번 더 움직이지 않는다.
	 */
	static void movePlayers() {
		int[][] nextMap = new int[N][N];

		// 벽과 출구는 움직이지 않으므로 먼저 그대로 복사한다.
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

				// 같은 칸에 있는 참가자는 모두 같은 칸으로 움직이므로 한꺼번에 처리한다.
				int playerCount = -map[x][y];
				Location next = getNextLocation(x, y);

				// 움직일 수 있는 칸이 없으면 그 자리에 있는다.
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

	// 벽이 아니면서 지금 있는 칸보다 출구에 더 가까운 칸을 상, 하, 좌, 우 순서로 찾는다.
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

	/*
	 * 참가자를 한 명 이상, 그리고 출구를 포함하는 가장 작은 정사각형을 찾는다.
	 * 크기가 같으면 왼쪽 위의 행이 작은 것, 행도 같으면 열이 작은 것이 우선이다.
	 * 크기, 행, 열을 작은 값부터 확인하므로 처음 찾은 것이 답이다.
	 */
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

	/*
	 * 정사각형을 시계 방향으로 90도 회전하고, 그 안에 있는 벽의 내구도를 1씩 줄인다.
	 * 정사각형 안의 (i, j)는 (j, size-1-i)로 이동한다.
	 */
	static void rotate() {
		int[][] rotated = new int[squareSize][squareSize];

		for(int i=0; i<squareSize; i++) {
			for(int j=0; j<squareSize; j++) {
				int value = map[squareX+i][squareY+j];

				// 벽만 내구도를 줄인다. 1이었던 벽은 0이 되어 빈 칸이 된다.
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

		// 출구도 함께 회전했으므로 위치를 다시 찾는다.
		exit = findExit();
	}

	static boolean isFinished() {
		return currentTime >= K || remainPlayerCount == 0;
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
