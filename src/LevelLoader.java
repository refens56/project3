import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LevelLoader {
    private static final int CELL_SIZE=80;
    private static final int COLUMNS =GamePanel.WIDTH/CELL_SIZE;
    private static final int ROWS=GamePanel.HEIGHT/CELL_SIZE;
    private final List<String> rows=new ArrayList<>();

    public LevelLoader(String resourcePath) {
        InputStream inputStream=LevelLoader.class.getResourceAsStream(resourcePath);
        if (inputStream==null) throw new IllegalArgumentException("Файл комнаты не найден "+resourcePath);
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))){
            String line;
            while ((line=reader.readLine())!=null) rows.add(line);

        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось прочитать "+resourcePath,exception);
        }
        validate();

    }
    private void validate(){
        if (rows.size() != ROWS) {
            throw new IllegalArgumentException("В комнате должно быть " + ROWS + " строк");
        }

        int playerCount = 0;
        for (int row = 0; row < ROWS; row++) {
            String line = rows.get(row);
            if (line.length() != COLUMNS) {
                throw new IllegalArgumentException(
                        "Строка " + (row + 1) + " должна содержать " + COLUMNS + " символов");
            }

            for (int column = 0; column < COLUMNS; column++) {
                char tile = line.charAt(column);
                if (".PWGB".indexOf(tile) == -1) {
                    throw new IllegalArgumentException("Неизвестный символ '" + tile
                            + "', строка " + (row + 1) + ", столбец " + (column + 1));
                }
                if (tile == 'P') {
                    playerCount++;
                }
            }
        }

        if (playerCount != 1) {
            throw new IllegalArgumentException("В комнате нужна ровно одна клетка P");
        }
    }


    public Room createRoom() {
        List<Enemy> enemies = new ArrayList<>();
        Player player = null;
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                int x = column * CELL_SIZE;
                int y = row * CELL_SIZE;
                switch (rows.get(row).charAt(column)) {
                    case 'P': player = new Player(x, y); break;
                    case 'W': enemies.add(new Enemy(x, y, 10, 2.0, "wolf_0.png")); break;
                    case 'G': enemies.add(new Enemy(x, y, 8, 1.0, "gnome_0.png")); break;
                    case 'B': enemies.add(new Enemy(x, y, 20, 0.7, "bear_0.png")); break;
                    case '.': break;
                }
            }
        }
        return new Room(player, enemies);
    }

    public static final class Room {
        private final Player player;
        private final List<Enemy> enemies;

        private Room(Player player, List<Enemy> enemies) {
            this.player = player;
            this.enemies = enemies;
        }

        public Player getPlayer() {
            return player;
        }

        public List<Enemy> getEnemies() {
            return enemies;
        }
    }



}
