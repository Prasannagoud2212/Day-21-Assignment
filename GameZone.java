package com.codegnan.oopexamples;

import java.util.Scanner;

public class GameZone {
	public static int calculateTotalPoints(int totalGames) {
		//calcualate  base points
		int points = totalGames*10;
		//validate if points exceed 10000 cap to 10000
		if(points>10000) {
			points=10000;
		}
		//return valid total points
		return points;
	}
    //non static methods: calculate points specific game type
	public int calculateGameTypePoints(int games, String gameType) {
		int points=0;
		if(gameType.equalsIgnoreCase("puzzle")) {
			points=games*15;
		}else {
			if(gameType.equalsIgnoreCase("Action"));
			points=games*20;
		}
	
	//validate: if points exceed 10000 cap to 10000
	if(points>10000) {
		points=10000;
	}
	return points;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		//read number of total games played(static method)
		int totalGames=sc.nextInt();
		//read numver of games played by one player(for instance method)
		int games = sc.nextInt();
		sc.nextLine();
		//read a type og game(puzzle or action)
		String gameType=sc.nextLine();
		//call static metjod directly using class name
		int totalPoints=GameZone.calculateTotalPoints(totalGames);
		GameZone player = new GameZone();
		int gamePoints=player.calculateGameTypePoints(games, gameType);
		System.out.println(totalPoints+" "+gamePoints);
		sc.close();
	}
}
		

	


