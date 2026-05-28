import java.util.Random;
import java.util.Scanner;

public class Game {
	Hero hero;
	Monster[] monsters;
	int stage;

	void start() {
//		1. 게임 시작 메시지 출력
		System.out.println("=== RPG Game Start ===");
		System.out.println("용사 " + hero.name + " 이여, 모험을 시작하라!");

//		2. 몬스터 랜덤 조우
		monsters = new Monster[3];
		monsters[0] = new Monster("슬라임", 30, 5, new Item("힐링 포션", 20));
		monsters[1] = new Monster("고블린", 50, 10, new Item("힐링 포션", 30));
		monsters[2] = new Monster("드래곤", 80, 20, new Item("힐링 포션", 50));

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
		System.out.println(m.name + " 몬스터를 만났습니다!");
		Scanner scanner = new Scanner(System.in);

		while(!m.isDead()) {
			System.out.println("1: 공격 /2 : 도망");
			int action = scanner.nextInt();

			if(action == 1) {
				hero.attackMonster(m);
				System.out.println(m.name + " 에게 " + hero.attack + " 데미지를 입혔습니다!");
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
		System.out.println(m.dropItem.name + " 아이템을 얻었습니다!");
		hero.heal(m.dropItem);
		System.out.println("회복 완료! 현재 hp: " + hero.hp );
	}

	void showStatus() {

	}

	Game(Hero hero) {
		this.hero = hero;
		this.stage = 1;

	}
}
