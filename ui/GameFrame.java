package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import game.GameCharacter;

public class GameFrame extends JFrame
{
    private CharacterPanel playerPanel;
    private CharacterPanel monsterPanel;
    private JTextArea logArea;

    public GameFrame()
    {
        super("턴제 RPG - Round 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);    // 화면 가운데에 띄움
        setLayout(new BorderLayout());

        playerPanel = new CharacterPanel();
        monsterPanel = new CharacterPanel();

        // 플레이어는 왼쪽, 몬스터는 오른쪽
        JPanel characters = new JPanel(new GridLayout(1, 2, 12, 0));
        characters.add(playerPanel);
        characters.add(monsterPanel);
        add(characters, BorderLayout.NORTH);

        // 전투 로그: 사용자가 고칠 수 없게 하고, 길어지면 스크롤
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        add(new JScrollPane(logArea), BorderLayout.CENTER);

        // 행동 버튼: 공격, 스킬, 아이템, 도망
        JButton attackButton = new JButton("공격");
        JButton skillButton = new JButton("스킬");
        JButton itemButton = new JButton("아이템");
        JButton runButton = new JButton("도망");

        JPanel buttons = new JPanel(new GridLayout(1, 4, 8, 0));
        buttons.add(attackButton);
        buttons.add(skillButton);
        buttons.add(itemButton);
        buttons.add(runButton);
        add(buttons, BorderLayout.SOUTH);

        // 엔진 연결 전이라 고정값 캐릭터로 표시
        playerPanel.update(new GameCharacter("Foobar the Warrior", 100, 50));
        monsterPanel.update(new GameCharacter("Slime the Great", 200, 10));
    }
}
