public class Main {
	public static void main(String[] args) {
		Hero hero = new Hero("iron-man", 100, 10);
		Game game = new Game(hero);

		game.start();
	}
}
