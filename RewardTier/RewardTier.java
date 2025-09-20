package RewardTier;

import Project.Project;

public interface RewardTier {
    String getNameRewardTier();
    int getValueRewardTier();
    int getNowReward();
    Project getProject();
}