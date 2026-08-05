public class Monster {
	private final String name;
	private int hp;
	private final int attack;
	private final Item dropItem;

	boolean isDead() {
		return hp <= 0;
	}

	Monster(String name, int hp, int attack, Item dropItem) {
		this.name = name;
		this.hp = hp;
		this.attack = attack;
		this.dropItem = dropItem;
	}

	public String getName() {
		return name;
	}

	public Item getDropItem() {
		return dropItem;
	}

	public int getHp() {
		return hp;
	}

	public void takeDamage(int damage) {
		hp -= damage;
	}

	public void printIntro() {
		System.out.println(name + " 몬스터를 만났습니다!");
	}
}
