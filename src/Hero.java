public class Hero {
	private final String name;
	private int hp;
	private final int maxHp;
	private final int attack;

	boolean isDead() {
		return hp <= 0;
	}

	void attackMonster(Monster m) {
		m.takeDamage(attack);
	}

	void heal(Item item) {
		hp = Math.min((hp + item.getHealAmount()), maxHp);
	}

	Hero(String name, int hp, int attack) {
		this.name = name;
		this.hp = hp;
		this.maxHp = hp;
		this.attack = attack;
	}

	public String getName() {
		return name;
	}

	public int getHp() {
		return hp;
	}

	public int getAttack() {
		return attack;
	}
}
