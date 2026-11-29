package ui;

import javax.swing.JFrame;

import game.GameCharacter;

public class GameFrame extends JFrame
{
    public GameFrame()
    {
        super("턴제 RPG");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);    // 화면 가운데에 띄움

        // 엔진 연결 전이라 고정값 캐릭터로 표시
        CharacterPanel playerPanel = new CharacterPanel();
        playerPanel.update(new GameCharacter("Foobar the Warrior", 100, 50));
        add(playerPanel);
    }
}
