package net.engineeringcode.codingtest.acmicpc.Problem21608;
import java.util.*;

/*
 * Baekjoon Online Judge > Problem > 21608 > 상어 초등학교
 * 문제주소: https://www.acmicpc.net/problem/21608
 * 작성자: 공학코드(engineeringcode93@gmail.com)
 *
 * 시뮬레이션 문제이다. 구현력이 중요하다.
 *
 * 좋아하는 학생의 자리를 찾아 그 주변만 보면, 좋아하는 학생이 아직 아무도 앉지 않은 경우를 따로 처리해야 한다.
 * 그래서 학생마다 빈 칸을 모두 확인하고, 세 가지 조건의 우선순위를 compareTo 하나에 모아 가장 좋은 칸을 고른다.
 * N이 최대 20이므로 학생 400명이 칸 400개를 모두 확인해도 충분히 빠르다.
 */

public class Solution1{
	static int N;
	static int totalPersonCount;
	static int lengthOfLikePerson;
	static int[][] mapClass; // 칸에 앉은 학생의 번호. 0이면 빈 칸이다.
	static int[][] mapLikePerson; // 한 줄에 학생의 번호(0번 열)와 그 학생이 좋아하는 학생 4명의 번호(1~4번 열)가 있다.

	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

	// 인접한 칸에 앉은 좋아하는 학생의 수(0~4명)에 따른 만족도
	static int[] satisfaction = {0, 1, 10, 100, 1000};

	static class Position implements Comparable<Position>{
		public int x;
		public int y;
		public int likeAdjacentCount;
		public int emptyAdjacentCount;

		public Position(int x, int y) {
			this.x = x;
			this.y = y;
		}

		// 먼저 골라야 하는 칸이 앞에 오도록 비교한다.
		@Override
		public int compareTo(Position o) {
			// 1. 좋아하는 학생이 인접한 칸에 가장 많은 칸
			if(likeAdjacentCount != o.likeAdjacentCount) {
				return o.likeAdjacentCount - likeAdjacentCount;
			}
			// 2. 인접한 칸 중에서 비어있는 칸이 가장 많은 칸
			if(emptyAdjacentCount != o.emptyAdjacentCount) {
				return o.emptyAdjacentCount - emptyAdjacentCount;
			}
			// 3. 행의 번호가 가장 작은 칸, 행도 같으면 열의 번호가 가장 작은 칸
			if(x != o.x) {
				return x - o.x;
			}
			return y - o.y;
		}
	}

	public static void main(String args[]) throws Exception
	{
		//Scanner sc = new Scanner(System.in);

		// 예제 입력 1. 정답은 54이다.
		Scanner sc = new Scanner("3\r\n"
				+ "4 2 5 1 7\r\n"
				+ "3 1 9 4 5\r\n"
				+ "9 8 1 2 3\r\n"
				+ "8 1 9 3 4\r\n"
				+ "7 2 3 4 8\r\n"
				+ "1 9 2 5 7\r\n"
				+ "6 5 2 3 4\r\n"
				+ "5 1 9 2 8\r\n"
				+ "2 9 3 1 4");

		N = sc.nextInt();
		totalPersonCount = N*N;
		lengthOfLikePerson = 5;
		mapClass = new int[N][N];
		mapLikePerson = new int[totalPersonCount][lengthOfLikePerson];

		for(int i=0; i<totalPersonCount; i++) {
			for(int j=0; j<lengthOfLikePerson; j++) {
				mapLikePerson[i][j] = sc.nextInt();
			}
		}

		System.out.println(simulation());
	}

	static int simulation() {
		// 선생님이 정한 순서대로 자리를 정한다.
		for(int i=0; i<totalPersonCount; i++) {
			Position best = getBestPosition(mapLikePerson[i]);
			mapClass[best.x][best.y] = mapLikePerson[i][0];
			//printArray(mapClass);
		}

		// 만족도는 자리 배치가 모두 끝난 후에 구할 수 있다.
		return getTotalSatisfaction();
	}

	// 빈 칸을 모두 확인하여 이 학생에게 가장 좋은 칸을 찾는다.
	static Position getBestPosition(int[] likePersonList) {
		Position best = null;

		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(mapClass[i][j] != 0) {
					continue;
				}

				Position pos = new Position(i, j);
				pos.likeAdjacentCount = getCountAdjacentLike(pos, likePersonList);
				pos.emptyAdjacentCount = getCountAdjacentEmpty(pos);

				if(best == null || pos.compareTo(best) < 0) {
					best = pos;
				}
			}
		}

		return best;
	}

	static int getTotalSatisfaction() {
		int sum = 0;

		for(int i=0; i<totalPersonCount; i++) {
			Position pos = findPerson(mapLikePerson[i][0]);
			sum += satisfaction[getCountAdjacentLike(pos, mapLikePerson[i])];
		}

		return sum;
	}

	static Position findPerson(int id) {
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(mapClass[i][j] == id) {
					return new Position(i, j);
				}
			}
		}

		return null;
	}

	static int getCountAdjacentLike(Position pos, int[] likePersonList) {
		int count = 0;

		for(int n=0; n<4; n++) {
			int nx = pos.x+dx[n];
			int ny = pos.y+dy[n];

			if(!isInRange(nx, ny)) {
				continue;
			}

			// 0번 열은 자기 자신의 번호이므로 1번 열부터 비교한다.
			for(int i=1; i<lengthOfLikePerson; i++) {
				if(mapClass[nx][ny] == likePersonList[i]) {
					++count;
				}
			}
		}

		return count;
	}

	static int getCountAdjacentEmpty(Position pos) {
		int count = 0;

		for(int n=0; n<4; n++) {
			int nx = pos.x+dx[n];
			int ny = pos.y+dy[n];

			// 교실 밖은 빈 칸으로 세지 않는다.
			if(isInRange(nx, ny) && mapClass[nx][ny] == 0) {
				++count;
			}
		}

		return count;
	}

	static boolean isInRange(int x, int y) {
		return x >= 0 && x < N && y >= 0 && y < N;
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
