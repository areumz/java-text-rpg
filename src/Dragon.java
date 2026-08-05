public class Dragon extends Monster{
	public Dragon(String name, int hp, int attack, Item dropItem) {
		super(name, hp, attack, dropItem);
	}

	@Override
	public void printIntro() {
		System.out.println("Roooaar! A dragon has appeared!");
	}

	@Override
	public void takeDamage(int damage) {
		super.takeDamage(damage);

		if(getHp() <= 30) {
			System.out.println("The dragon is enraged!");
		}
	}
}
