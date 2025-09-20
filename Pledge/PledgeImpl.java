package Pledge;

import Project.Project;
import RewardTier.RewardTier;

public class PledgeImpl implements Pledge {
    private String user;
    private Project project;
    private String dateTime;
    private int amount;
    private RewardTier rewardTier;

    public PledgeImpl(String user, Project project, String dateTime, int amount, RewardTier rewardTier) {
        this.user = user;
        this.project = project;
        this.dateTime = dateTime;
        this.amount = amount;
        this.rewardTier = rewardTier;
    }

    @Override
    public String getUser() {
        return user;
    }

    @Override
    public Project getProject() {
        return project;
    }

    @Override
    public String getDateTime() {
        return dateTime;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public RewardTier getRewardTier() {
        return rewardTier;
    }
}