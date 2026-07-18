import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

    //Configuracion de pantalla
    final int originalTileSize =  16;  //16x16
    final int scale  = 3;

    final int tileSize = originalTileSize * scale; // 48x48
    final int MaxScreenCol = 16;
    final int MaxScreenRow = 12;
    final int ScreenWidth =tileSize * MaxScreenCol; //768 pixeles
    final int ScreenHeight = tileSize * MaxScreenRow; // 576 pixeles

    Thread gameThread;

    public GamePanel() {
        this.setPreferredSize(new Dimension(ScreenWidth, ScreenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
    }

    public void startGameThread (){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

    }
}
