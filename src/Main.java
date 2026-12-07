//Функционал

import javax.swing.*;

public class Main {
    public static void main(String[] args){
        JFrame window= new JFrame(" ");
        GamePanel gamePanel= new GamePanel();
        window.add(gamePanel);
        window.pack();
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
        gamePanel.start();
    }
}
//public-модификатор роступа (доступ имеется ко всем директориям)
//JFrame-свои поля есть, свой конструктор, набор методов, экземпляры реализуют.(шаблон, описание)
