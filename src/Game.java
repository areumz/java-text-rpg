import java.util.Random;
import java.util.Scanner;

public class Game {
	Hero hero;
	Monster[] monsters;
	int stage;

    // 슬라임 관련 필드
	private static final int SLIME_HP = 30;
	private static final int SLIME_ATTACK = 5;
	private static final int SLIME_HEAL_AMOUNT = 20;

	// 고블린 관련 필드
	private static final int GOBLIN_HP = 50;
	private static final int GOBLIN_ATTACK = 10;
	private static final int GOBLIN_HEAL_AMOUNT = 30;

	// 드래곤 관련 필드
	private static final int DRAGON_HP = 80;
	private static final int DRAGON_ATTACK = 20;
	private static final int DRAGON_HEAL_AMOUNT = 50;

	void start() {
//		1. 게임 시작 메시지 출력
		System.out.println("=== RPG Game Start ===");
		System.out.println("용사 " + hero.getName() + " 이여, 모험을 시작하라!");

//		2. 몬스터 랜덤 조우
		monsters = new Monster[3];
		monsters[0] = new Monster("슬라임", SLIME_HP, SLIME_ATTACK, new Item("힐링 포션", SLIME_HEAL_AMOUNT));
		monsters[1] = new Monster("고블린", GOBLIN_HP, GOBLIN_ATTACK, new Item("힐링 포션", GOBLIN_HEAL_AMOUNT));
		monsters[2] = new Monster("드래곤", DRAGON_HP, DRAGON_ATTACK, new Item("힐링 포션", DRAGON_HEAL_AMOUNT));

		Random random = new Random();
		int index = random.nextInt(monsters.length);

		Monster currentMonster = monsters[index];

//		3. 전투 시작 4. 몬스터 죽으면 아이템 드롭
		battle(currentMonster);

//		5. 다음 스테이지 또는 게임 클리어
		if(currentMonster.isDead()) {
			System.out.println("몬스터를 처치했습니다!");
		} else {
			System.out.println("GAME OVER!");
		}
	}

	void battle(Monster m) {
		System.out.println(m.getName() + " 몬스터를 만났습니다!");
		Scanner scanner = new Scanner(System.in);

		while(!m.isDead()) {
			System.out.println("1: 공격 /2 : 도망");
			int action = scanner.nextInt();

			if(action == 1) {
				hero.attackMonster(m);
				System.out.println(m.getName() + " 에게 " + hero.getAttack() + " 데미지를 입혔습니다!");
				if(m.isDead()) {
					dropItem(m);
				}
			} else if(action == 2) {
				System.out.println("도망가세요!");
				return;
			} else {
				System.out.println("잘못된 옵션입니다.");
				return;
			}
		}

	}

	void dropItem(Monster m) {
		System.out.println(m.getDropItem().getName() + " 아이템을 얻었습니다!");
		hero.heal(m.getDropItem());
		System.out.println("회복 완료! 현재 hp: " + hero.getHp() );
	}

	void showStatus() {

	}

	Game(Hero hero) {
		this.hero = hero;
		this.stage = 1;

	}
}
