public interface Skillable {
    String getSkillName();
    int getSkillMpCost();
    int getSkillMaxCooldown();
    String useSkill(GameCharacter target);
}