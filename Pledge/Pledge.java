package Pledge;

import Project.Project;
import RewardTier.RewardTier;

public interface Pledge {
    String getUser();
    Project getProject();
    String getDateTime();
    int getAmount();
    RewardTier getRewardTier(); // เพิ่มเมธอดนี้
}