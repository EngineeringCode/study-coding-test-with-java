package net.engineeringcode.codingtest.acmicpc.Problem21608;
import java.util.*;

/*
 * Baekjoon Online Judge > Problem > 21608 > 상어 초등학교
 * 문제주소: https://www.acmicpc.net/problem/21608
 * 작성자: 공학코드(engineeringcode93@gmail.com)
 * 
 * 시뮬레이션 문제이다. 구현력이 중요하다.
 * 
 */

class Position implements Comparable<Position>{
	public int x;
	public int y;
	public int emptyAdjacentCount;
	
	public Position() {
		
	}
	
	public Position(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public int compareTo(Position o) {
		if(emptyAdjacentCount < o.emptyAdjacentCount) {
			return -1;
		}
		if(emptyAdjacentCount < o.emptyAdjacentCount) {
			
		}
		return 0;
	}
}

public class Main{
	static int N;
	static int totalPersonCount;
	static int lengthOfLikePerson;
	static int[][] mapClass;
	static int[][] mapLikePerson;
		
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		/*
		Scanner sc = new Scanner("5\r\n" + 
				"0 0 0 0 0\r\n" + 
				"0 0 0 0 0\r\n" + 
				"0 100 0 0 0\r\n" + 
				"0 0 0 0 0\r\n" + 
				"0 0 0 0 0");
		*/
		N = sc.nextInt();
		totalPersonCount = N*N;
		lengthOfLikePerson = 5;
		mapClass = new int[N][N];
		mapLikePerson = new int[totalPersonCount][lengthOfLikePerson];
		
		for(int i=0;i<totalPersonCount;i++) {
			for(int j=0;j<lengthOfLikePerson;j++) {
				mapLikePerson[i][j] = sc.nextInt();
			}
		}
		
		/*
		for(int i=0;i<N;i++) {
			for(int j=0;j<N;j++) {
				System.out.print(map[i][j]+" ");
			}
			System.out.println();
		}
		*/
		
		System.out.println(simulation());
	}
	
	static int simulation() {
		return 0;
	}
	
	static Position findLikePerson(int id){
		
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				if(mapClass[i][j] == id) {
					return new Position(i, j);
				}
			}
		}
		
		return null;
	}
	
	static int getCountAdjacentEmpty(Position pos) {
		int count = 0;
		if(mapClass[pos.x][pos.y-1] == 0) {
			++count;
		}
		if(mapClass[pos.x-1][pos.y] == 0) {
			++count;
		}
		if(mapClass[pos.x][pos.y+1] == 0) {
			++count;
		}
		if(mapClass[pos.x+1][pos.y] == 0) {
			++count;
		}
		return count;
	}
	
	static Position getBestPosition(int[] likePersonList) {		
		Position[] posList = new Position[likePersonList.length];
		
		for(int i=0; i<likePersonList.length; i++) {
			Position targetPos = findLikePerson(likePersonList[i]);
			targetPos.emptyAdjacentCount = getCountAdjacentEmpty(targetPos);
			posList[i] = targetPos;
		}
		
		//posList
		
		return null;
	}
}