import org.example.game.LevelPresets;
import org.junit.Test;
import org.example.game.Level;

public class TestTest {
    @Test
    public void test() {
        Level level = new Level(LevelPresets.getLevelConfig(1));
        System.out.println(level.getTotalZombies());
    }
}
