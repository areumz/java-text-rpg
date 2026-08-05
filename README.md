# ⚔️ java-text-rpg

Java 학습 목적으로 만든 콘솔 기반 텍스트 RPG 게임

---

## 🎮 게임 흐름

```
1. 이름 입력 → 캐릭터 생성
2. 몬스터 랜덤 조우
3. 턴제 전투 (공격 / 도망 선택)
4. 몬스터 처치 시 아이템 드롭
5. 보스 처치 → 게임 클리어
```

---

## 🕹️ 플레이 방법

```bash
# 컴파일
javac src/*.java

# 실행
java -cp src Main
```

---

## 🏗️ 클래스 구조

```
Hero
├── name: String         // 캐릭터 이름
├── hp: int              // 현재 체력
├── maxHp: int           // 최대 체력
├── attack: int          // 공격력
├── attackMonster(Monster m)
├── heal(Item item)
└── isDead(): boolean

Monster (부모 클래스)
├── name: String         // 몬스터 이름
├── hp: int              // 체력
├── attack: int          // 공격력
├── dropItem: Item       // 드롭 아이템
├── takeDamage(int damage) // 데미지만큼 HP 감소
├── printIntro()         // 등장 메시지 출력
└── isDead(): boolean

Slime extends Monster
Goblin extends Monster
Dragon extends Monster
├── printIntro() 오버라이딩       // 포효 등장 메시지
└── takeDamage() 오버라이딩       // hp 30 이하 시 분노 메시지 출력

Item
├── name: String         // 아이템 이름
└── healAmount: int      // 회복량

Game
├── hero: Hero
├── monsters: Monster[]
├── stage: int           // 현재 스테이지
├── start()
├── battle(Monster m)
├── dropItem(Monster m)
└── showStatus()
```

---

## 📁 프로젝트 구조

```
java-text-rpg/
└── src/
    ├── Main.java
    ├── Game.java
    ├── Hero.java
    ├── Monster.java
    ├── Slime.java
    ├── Goblin.java
    ├── Dragon.java
    └── Item.java
```

---

## 📝 버전 기록

| 버전     | 내용                                          |
|--------|---------------------------------------------|
| v1.0   | 클래스/생성자 기반으로 기본 구조 구현                       |
| v1.0.1 | private/final 캡슐화, static final 상수화         |
| v1.1   | 상속 구조로 리팩토링 (Slime/Goblin/Dragon), 다형성 적용   |
| v1.2   | (예정) 컬렉션 적용, 아이템 다양화                        |

> Java 강의를 들으면서 배운 개념을 바로 적용하고,  
> 새로운 개념을 배울 때마다 코드를 개선해나가는 방식으로 진행

---

## 🛠️ 사용 기술

- Java 17
- OOP (클래스, 객체, 생성자, 메서드, 상속, 다형성)
