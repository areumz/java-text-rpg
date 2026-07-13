public class Item {
	private final String name;
	private final int healAmount;

	Item(String name, int healAmount) {
		this.name = name;
		this.healAmount = healAmount;
	}

	public String getName() {
		return name;
	}

	public int getHealAmount() {
		return healAmount;
	}
}
