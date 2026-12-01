//Функционал

import javax.swing.*;

public class Main {
    public static void main(String[] args){
        JFrame window= new JFrame(" ");
        GamePanel gamepanel1= new GamePanel();
        window.add(gamepanel1);
        window.pack();
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
        gamepanel1.start();
    }
}
//public-модификатор роступа (доступ имеется ко всем директориям)
//JFrame-свои поля есть, свой конструктор, набор методов, экземпляры реализуют.(шаблон, описание)
