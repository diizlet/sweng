import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dragon extends GameCharacter {
    private static final int BASE_HP = 400;
    private static final int BASE_STRENGTH = 25;

    private final int maxHealthPoint;
    private final Random random;

    public Dragon(Difficulty difficulty) {
        super("Dragon", calculateScaledHp(difficulty), calculateScaledStrength(difficulty));
        this.maxHealthPoint = getHealthPoint();
        this.random = new Random();
    }

    private static int calculateScaledHp(Difficulty difficulty) {
        return (int) Math.round(BASE_HP * getDifficultyMultiplier(difficulty));
    }

    private static int calculateScaledStrength(Difficulty difficulty) {
        return (int) Math.round(BASE_STRENGTH * getDifficultyMultiplier(difficulty));
    }

    private static double getDifficultyMultiplier(Difficulty difficulty) {
        if (difficulty == Difficulty.EASY) {
            return 0.8;
        } else if (difficulty == Difficulty.HARD) {
            return 1.3;
        }
        return 1.0;
    }

    public int getMaxHealthPoint() {
        return maxHealthPoint;
    }

    public PlayerCharacter selectTarget(List<PlayerCharacter> party) {
        List<PlayerCharacter> aliveMembers = new ArrayList<>();
        for (PlayerCharacter member : party) {
            if (!member.isDead()) {
                aliveMembers.add(member);
            }
        }
        if (aliveMembers.isEmpty()) {
            return null;
        }
        return aliveMembers.get(random.nextInt(aliveMembers.size()));
    }

    public String takeTurn(PlayerCharacter target) {
        if (target == null || target.isDead()) {
            return getName() + "이(가) 공격할 대상을 찾지 못했습니다.";
        }

        int damage = getStrength();
        target.setHealthPoint(Math.max(0, target.getHealthPoint() - damage));
        return getName() + "의 공격! " + target.getName() + "에게 " + damage + "의 피해를 입혔습니다.";
    }

    public GameCharacterStatus toStatus() {
        return new GameCharacterStatus(
                getName(),
                getHealthPoint(),
                maxHealthPoint,
                0,
                0,
                getStrength(),
                false,
                0
        );
    }
}