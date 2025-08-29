package view;

import controller.ThreadPing;

public class Main {
	public static void main(String[] args) {
		ThreadPing u = new ThreadPing("UOL", "www.google.com");
		ThreadPing t = new ThreadPing("Terra", "www.uol.com.br");
		ThreadPing g = new ThreadPing("Google", "www.google.com");
		u.start();
		t.start();
		g.start();
	}
}
