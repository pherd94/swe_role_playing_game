package ui;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import game.GameCharacter;

/* 캐릭터 한 명의 이름·HP·힘을 보여주는 패널 */
public class CharacterPanel extends JPanel
{
    private JLabel nameLabel;
    private JProgressBar hpBar;
    private JLabel strengthLabel;

    public CharacterPanel()
    {
        setLayout(new GridLayout(3, 1, 0, 6));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        nameLabel = new JLabel();
        hpBar = new JProgressBar();
        hpBar.setStringPainted(true);   // 바 위에 "HP 50 / 100" 글자 표시
        strengthLabel = new JLabel();

        add(nameLabel);
        add(hpBar);
        add(strengthLabel);
    }

    public void update(GameCharacter character)
    {
        int hp = character.getHealthPoint();
        int maxHp = character.getMaxHealthPoint();

        nameLabel.setText(character.getName());
        hpBar.setMaximum(maxHp);
        hpBar.setValue(Math.max(hp, 0));    // HP가 음수여도 바는 0으로 그림
        hpBar.setString("HP " + hp + " / " + maxHp);
        strengthLabel.setText("Strength: " + character.getStrength());
    }
}
