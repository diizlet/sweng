import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dragon extends GameCharacter {
    private static final int BASE_HP = 400;
    private static final int BASE_STRENGTH = 25;

    private final int maxHealthPoint;
    private int magicPoint;
    private final int maxMagicPoint;
    private final Random random;

    public Dragon(Difficulty difficulty) {
        super("Dragon", calculateScaledHp(difficulty), calculateScaledStrength(difficulty));
        this.maxHealthPoint = getHealthPoint();
        this.maxMagicPoint = 100;
        this.magicPoint = 100;
        this.random = new Random();
    }

    private static int calculateScaledHp(Difficulty difficulty) {
        double multiplier = getDifficultyMultiplier(difficulty);
        return (int) Math.round(BASE_HP * multiplier);
    }

    private static int calculateScaledStrength(Difficulty difficulty) {
        double multiplier = getDifficultyMultiplier(difficulty);
        return (int) Math.round(BASE_STRENGTH * multiplier);
    }

    private static double getDifficultyMultiplier(Difficulty difficulty) {
        if (difficulty == Difficulty.EASY) {
            return 0.8;
        } else if (difficulty == Difficulty.HARD) {
            return 1.3;
        }
        return 1.0; // NORMAL 기본값
    }

    public int getMaxHealthPoint() {
        return maxHealthPoint;
    }

    public int getMagicPoint() {
        return magicPoint;
    }

    public int getMaxMagicPoint() {
        return maxMagicPoint;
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

        // 체력이 40% 이하이고 MP가 30 이상이면 화염 브레스(1.4배 피해) 발동
        if (getHealthPoint() <= maxHealthPoint * 0.4 && magicPoint >= 30) {
            magicPoint -= 30;
            int breathDamage = (int) Math.round(getStrength() * 1.4);
            target.setHealthPoint(Math.max(0, target.getHealthPoint() - breathDamage));
            return getName() + "의 화염 브레스! " + target.getName() + "에게 " + breathDamage + "의 치명적인 피해를 입혔습니다.";
        }

        int damage = getStrength();
        target.setHealthPoint(Math.max(0, target.getHealthPoint() - damage));
        return getName() + "의 발톱 공격! " + target.getName() + "에게 " + damage + "의 피해를 입혔습니다.";
    }

    public GameCharacterStatus toStatus() {
        return new GameCharacterStatus(
                getName(),
                getHealthPoint(),
                maxHealthPoint,
                magicPoint,
                maxMagicPoint,
                getStrength(),
                false,
                0
        );
    }
}