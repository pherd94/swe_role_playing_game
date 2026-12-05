package game;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BattleEngine implements GameEngine {
    private static final int LAST_STAGE = 3;
    private GameCharacter player;
    private GameCharacter monster;
    private List<Skill> skills;
    private List<Item> items;
    private int round;
    private int stage;
    private boolean gameOver;
    private boolean playerWin;

    public BattleEngine() { startGame("Foobar the Warrior"); }

    @Override
    public void startGame(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) playerName = "Foobar the Warrior";
        player = new GameCharacter(playerName, 100, 50);
        skills = Collections.unmodifiableList(Arrays.asList(
                new Skill(0, "강타", 80, 2), new Skill(1, "필살기", 120, 4)));
        items = Collections.singletonList(new Item(0, "회복 물약", 30, 3));
        stage = 1;
        round = 1;
        gameOver = false;
        playerWin = false;
        monster = createMonster();
    }

    private GameCharacter createMonster() {
        switch (stage) {
            case 1: return new GameCharacter("Slime the Great", 200, 10);
            case 2: return new GameCharacter("Goblin Warrior", 240, 15);
            case 3: return new GameCharacter("Dragon King", 300, 20);
            default: throw new IllegalStateException("Invalid stage");
        }
    }

    @Override
    public String playerAttack() {
        if (isGameOver()) return "이미 게임이 종료되었습니다.";
        int damage = player.attack(monster);
        return finishAction(attackLog(player, monster, damage));
    }

    @Override
    public String useSkill(int skillId) {
        if (isGameOver()) return "이미 게임이 종료되었습니다.";
        if (skillId < 0 || skillId >= skills.size()) return "존재하지 않는 스킬입니다.";
        Skill skill = skills.get(skillId);
        if (!skill.isReady()) return "스킬 쿨타임이 " + skill.getRemainingCooldown() + "턴 남았습니다.";
        player.setLastHitCritical(false);
        skill.use();
        monster.setHealthPoint(monster.getHealthPoint() - skill.getDamage());
        return finishAction(player.getName() + "의 " + skill.getName() + "! " + monster.getName()
                + "에게 " + skill.getDamage() + " 데미지.");
    }

    @Override
    public String useItem(int itemId) {
        if (isGameOver()) return "이미 게임이 종료되었습니다.";
        if (itemId < 0 || itemId >= items.size()) return "존재하지 않는 아이템입니다.";
        Item item = items.get(itemId);
        if (!item.isAvailable()) return "남은 아이템이 없습니다.";
        player.setLastHitCritical(false);
        int before = player.getHealthPoint();
        player.setHealthPoint(before + Math.min(item.getHealAmount(), player.getMaxHealthPoint() - before));
        item.use();
        return finishAction(item.getName() + " 사용! HP " + (player.getHealthPoint() - before)
                + " 회복 (남은 개수: " + item.getCount() + ").");
    }

    // 처치한 몬스터는 반격하지 않는다. 성공한 행동만 턴을 소비한다.
    private String finishAction(String log) {
        if (monster.isDead()) {
            log += "\n" + monster.getName() + " 처치!";
            endTurn();
            if (stage == LAST_STAGE) {
                gameOver = true;
                playerWin = true;
                return log + "\n모든 스테이지 클리어! 승리했습니다.";
            }
            nextStage();
            return log + "\n스테이지 " + stage + ": " + monster.getName() + " 등장!";
        }
        log += "\n" + monsterTurn();
        endTurn();
        if (player.isDead()) {
            gameOver = true;
            playerWin = false;
            log += "\n플레이어가 쓰러졌습니다. 패배했습니다.";
        }
        return log;
    }

    private String monsterTurn() {
        int damage = monster.attack(player);
        return attackLog(monster, player, damage);
    }

    private String attackLog(GameCharacter attacker, GameCharacter target, int damage) {
        return (attacker.isLastHitCritical() ? "[치명타] " : "") + attacker.getName()
                + "의 공격! " + target.getName() + "에게 " + damage + " 데미지.";
    }

    private void endTurn() {
        round++;
        for (Skill skill : skills) skill.tick();
    }

    private void nextStage() {
        stage++;
        round = 1;
        monster = createMonster();
    }

    @Override
    public String run() {
        if (isGameOver()) return "이미 게임이 종료되었습니다.";
        gameOver = true;
        playerWin = false;
        return "전투에서 도망쳤습니다. 패배했습니다.";
    }

    @Override public GameCharacter getPlayer() { return player; }
    @Override public GameCharacter getMonster() { return monster; }
    @Override public List<Skill> getSkills() { return skills; }
    @Override public List<Item> getItems() { return items; }
    @Override public int getRound() { return round; }
    @Override public int getStage() { return stage; }
    @Override public boolean isGameOver() { return gameOver || player.isDead(); }
    @Override public boolean isPlayerWin() { return playerWin; }
}
