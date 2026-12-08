public interface Skillable {
    String getSkillName();
    int getSkillMpCost();
    String useSkill(GameCharacter target);
}