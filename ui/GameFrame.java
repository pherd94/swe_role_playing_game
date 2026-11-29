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
    }
}
