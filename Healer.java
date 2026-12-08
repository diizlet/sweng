import java.util.List;

public class Healer extends PlayerCharacter {
    public Healer(String name) {
        super(name, 100, 80, 10);
    }

    @Override
    public String getSkillName() {
        return "치유의 빛";
    }

    @Override
    public int getSkillMpCost() {
        return 20;
    }

    @Override
    public String useSkill(GameCharacter target) {
        if (!canUseSkill()) {
            return "MP가 부족하여 " + getSkillName() + "을(를) 사용할 수 없습니다.";
        }

        setMagicPoint(getMagicPoint() - getSkillMpCost());
        int healAmount = 40;
        heal(healAmount);
        return getName() + "의 " + getSkillName() + "! 체력을 " + healAmount + " 회복했습니다.";
    }

    public String usePartyHeal(List<PlayerCharacter> party) {
        if (!canUseSkill()) {
            return "MP가 부족하여 " + getSkillName() + "을(를) 사용할 수 없습니다.";
        }

        setMagicPoint(getMagicPoint() - getSkillMpCost());
        int healAmount = 10;

        for (PlayerCharacter member : party) {
            if (!member.isDead()) {
                member.heal(healAmount);
            }
        }
        return getName() + "의 " + getSkillName() + "! 생존한 모든 파티원의 체력을 " + healAmount + "씩 회복했습니다.";
    }
}