package ui;

import javax.swing.JFrame;

public class GameFrame extends JFrame
{
    public GameFrame()
    {
        super("턴제 RPG");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);    // 화면 가운데에 띄움

        // 백엔드 연결 전이라 고정값으로 표시
        CharacterPanel playerPanel = new CharacterPanel();
        playerPanel.showStatus("Foobar the Warrior", 100, 100, 50);
        add(playerPanel);
    }
}
