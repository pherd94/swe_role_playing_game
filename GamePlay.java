import javax.swing.SwingUtilities;

import game.BattleEngine;
import ui.GameFrame;

public class GamePlay
{
    public static void main(String[] args)
    {
        // Swing 화면은 이벤트 디스패치 스레드(EDT)에서 만들어야 안전함
        SwingUtilities.invokeLater(() -> new GameFrame(new BattleEngine()).setVisible(true));
    }
}
