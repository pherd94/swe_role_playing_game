package game;

import java.util.List;

public interface GameEngine {
    void startGame(String playerName);
    String playerAttack();
    String useSkill(int skillId);
    String useItem(int itemId);
    String run();
    GameCharacter getPlayer();
    GameCharacter getMonster();
    List<Skill> getSkills();
    List<Item> getItems();
    int getRound();
    int getStage();
    boolean isGameOver();
    boolean isPlayerWin();
}
