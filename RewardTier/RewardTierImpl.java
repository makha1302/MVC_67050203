package RewardTier;

import Project.Project;

public class RewardTierImpl implements RewardTier {
    private String nameRewardTier;
    private int valueRewardTier;
    private int nowReward;
    private Project project;

    public RewardTierImpl(String nameRewardTier, int valueRewardTier, int nowReward, Project project) {
        this.nameRewardTier = nameRewardTier;
        this.valueRewardTier = valueRewardTier;
        this.nowReward = nowReward;
        this.project = project;
    }

    @Override
    public String getNameRewardTier() {
        return nameRewardTier;
    }

    @Override
    public int getValueRewardTier() {
        return valueRewardTier;
    }

    @Override
    public int getNowReward() {
        return nowReward;
    }

    public Project getProject() {
        return project;
    }

}
