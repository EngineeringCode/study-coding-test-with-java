package net.engineeringcode.codingtest.acmicpc.Problem21608;
import java.util.*;

/*
 * Baekjoon Online Judge > Problem > 21608 > 상어 초등학교
 * 문제주소: https://www.acmicpc.net/problem/21608
 * 작성자: 공학코드(engineeringcode93@gmail.com)
 *
 * 제출용 소스 코드
 *
 */

public class Main{
	static int N;
	static int totalPersonCount;
	static int lengthOfLikePerson;
	static int[][] mapClass;
	static int[][] mapLikePerson;

	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};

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

		@Override
		public int compareTo(Position o) {
			if(likeAdjacentCount != o.likeAdjacentCount) {
				return o.likeAdjacentCount - likeAdjacentCount;
			}
			if(emptyAdjacentCount != o.emptyAdjacentCount) {
				return o.emptyAdjacentCount - emptyAdjacentCount;
			}
			if(x != o.x) {
				return x - o.x;
			}
			return y - o.y;
		}
	}

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);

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
		for(int i=0; i<totalPersonCount; i++) {
			Position best = getBestPosition(mapLikePerson[i]);
			mapClass[best.x][best.y] = mapLikePerson[i][0];
		}

		return getTotalSatisfaction();
	}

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

			if(isInRange(nx, ny) && mapClass[nx][ny] == 0) {
				++count;
			}
		}

		return count;
	}

	static boolean isInRange(int x, int y) {
		return x >= 0 && x < N && y >= 0 && y < N;
	}
}
