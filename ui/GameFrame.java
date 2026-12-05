package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import game.GameEngine;
import game.Item;
import game.Skill;

public class GameFrame extends JFrame
{
    private GameEngine engine;
    private CharacterPanel playerPanel;
    private CharacterPanel monsterPanel;
    private JTextArea logArea;

    public GameFrame(GameEngine engine)
    {
        super("턴제 RPG");
        this.engine = engine;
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

        attackButton.addActionListener(e -> {
            int stage = engine.getStage();
            logArea.append(engine.playerAttack() + "\n");
            // 게임이 끝난 게 아니라 스테이지가 바뀌었으면 전환 화면을 띄움
            boolean stageChanged = !engine.isGameOver() && engine.getStage() != stage;
            refresh();
            if (stageChanged)
            {
                showStageTransition();
            }
        });

        skillButton.addActionListener(e -> showSkillDialog());
        itemButton.addActionListener(e -> showItemDialog());

        runButton.addActionListener(e -> {
            logArea.append(engine.run() + "\n");
            refresh();
        });

        engine.startGame("Foobar the Warrior");
        refresh();
    }

    // 엔진의 현재 상태를 화면에 다시 그림
    private void refresh()
    {
        playerPanel.update(engine.getPlayer());
        monsterPanel.update(engine.getMonster());
        setTitle("턴제 RPG - Stage " + engine.getStage() + " · Round " + engine.getRound());

        // 치명타를 맞은 쪽 패널을 빨갛게 강조 (null이면 원래 배경색)
        Color critical = new Color(255, 210, 210);
        monsterPanel.setBackground(engine.getPlayer().isLastHitCritical() ? critical : null);
        playerPanel.setBackground(engine.getMonster().isLastHitCritical() ? critical : null);

        if (engine.isGameOver())
        {
            showResult();
        }
    }

    // 스킬 목록을 버튼으로 보여주고, 고른 스킬로 한 턴 진행
    private void showSkillDialog()
    {
        JDialog dialog = new JDialog(this, "스킬 선택", true);
        dialog.setLayout(new GridLayout(0, 1, 0, 6));

        for (Skill skill : engine.getSkills())
        {
            String text = skill.isReady()
                    ? skill.getName() + " (데미지 " + skill.getDamage() + ")"
                    : skill.getName() + " (" + skill.getRemainingCooldown() + "턴 뒤 사용 가능)";
            JButton button = new JButton(text);
            button.setEnabled(skill.isReady());     // 쿨타임 중인 스킬은 고를 수 없음
            button.addActionListener(e -> {
                dialog.dispose();
                int stage = engine.getStage();
                logArea.append(engine.useSkill(skill.getId()) + "\n");
                boolean stageChanged = !engine.isGameOver() && engine.getStage() != stage;
                refresh();
                if (stageChanged)
                {
                    showStageTransition();
                }
            });
            dialog.add(button);
        }

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // 아이템 목록을 남은 개수와 함께 보여주고, 고른 아이템으로 한 턴 진행
    private void showItemDialog()
    {
        JDialog dialog = new JDialog(this, "아이템 선택", true);
        dialog.setLayout(new GridLayout(0, 1, 0, 6));

        for (Item item : engine.getItems())
        {
            JButton button = new JButton(item.getName() + " (HP " + item.getHealAmount() + " 회복, 남은 개수 " + item.getCount() + ")");
            button.setEnabled(item.isAvailable());  // 다 쓴 아이템은 고를 수 없음
            button.addActionListener(e -> {
                dialog.dispose();
                logArea.append(engine.useItem(item.getId()) + "\n");
                refresh();
            });
            dialog.add(button);
        }

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // 다음 스테이지 몬스터가 나왔음을 알려 줌
    private void showStageTransition()
    {
        monsterPanel.setBackground(null);   // 이전 몬스터를 친 치명타 강조가 새 몬스터에 남지 않게 지움
        String message = "스테이지 " + engine.getStage() + "\n" + engine.getMonster().getName() + " 등장";
        JOptionPane.showMessageDialog(this, message, "다음 스테이지", JOptionPane.INFORMATION_MESSAGE);
    }

    // 게임이 끝나면 승리/패배 결과 창을 띄우고, 다시 시작하거나 종료함
    private void showResult()
    {
        String message = engine.isPlayerWin() ? "승리했습니다." : "패배했습니다.";
        String[] options = {"다시 시작", "종료"};
        int choice = JOptionPane.showOptionDialog(this, message, "게임 결과",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (choice == 0)
        {
            engine.startGame(engine.getPlayer().getName());
            logArea.setText("");
            refresh();
        }
        else
        {
            dispose();
        }
    }
}
