public class Monster {
	String name;
	int hp;
	int attack;
	Item dropItem;

	boolean isDead() {
		return hp <= 0;
	}

	Monster(String name, int hp, int attack, Item dropItem) {
		this.name = name;
		this.hp = hp;
		this.attack = attack;
		this.dropItem = dropItem;
	}
}
