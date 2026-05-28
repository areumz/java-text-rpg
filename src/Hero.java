public class Hero {
	String name;
	int hp;
	int maxHp;
	int attack;

	boolean isDead() {
		return hp <= 0;
	}

	void attackMonster(Monster m) {
		m.hp -= attack;
	}

	void heal(Item item) {
		hp = Math.min((hp + item.healAmount), maxHp);
	}

	Hero(String name, int hp, int attack) {
		this.name = name;
		this.hp = hp;
		this.maxHp = hp;
		this.attack = attack;
	}
}
