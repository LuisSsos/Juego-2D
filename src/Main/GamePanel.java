package Main;

import entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

    //Configuracion de pantalla
    final int originalTileSize =  16;  //16x16
    final int scale  = 3;

    public final int tileSize = originalTileSize * scale; // 48x48
    final int MaxScreenCol = 16;
    final int MaxScreenRow = 12;
    final int ScreenWidth =tileSize * MaxScreenCol; //768 pixeles
    final int ScreenHeight = tileSize * MaxScreenRow; // 576 pixeles

    //FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;
    Player player = new Player(this,keyH);

    //posicion default del jugador
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;

    public GamePanel() {
        this.setPreferredSize(new Dimension(ScreenWidth, ScreenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread (){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000/FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

       while (gameThread != null){

            update();

            repaint();

           try {
               double remainingTime = nextDrawTime - System.nanoTime();
               remainingTime = remainingTime/1000000;

               if(remainingTime < 0){
                   remainingTime = 0;
               }

               Thread.sleep((long) remainingTime);

               nextDrawTime += drawInterval;

           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }

    public void update(){

        player.update();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        player.draw(g2);

        g2.dispose();
    }
}
